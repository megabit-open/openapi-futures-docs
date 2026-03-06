import logging
import threading
import websocket
import json
import ssl

is_connection_closed = False

logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')


def send_ping(ws):
    """
    每 25 秒发送一次 ping 消息保持连接。

    :param ws: WebSocket 客户端实例
    """
    global is_connection_closed
    while not is_connection_closed:
        try:
            if ws.sock and ws.sock.connected:
                ws.send(json.dumps({"action": "ping"}))
                logging.info("已发送 Ping")
            threading.Event().wait(25)
        except websocket.WebSocketConnectionClosedException:
            logging.info("连接已关闭，停止 Ping")
            is_connection_closed = True
            break
        except Exception as e:
            logging.info(f"发送 Ping 异常: {e}")


def send_wss_message(wss_url, message):
    """
    建立 WebSocket 连接并发送订阅消息。

    :param wss_url: WebSocket 服务器地址
    :param message: 订阅消息内容
    """
    def on_open(ws):
        global is_connection_closed
        is_connection_closed = False
        logging.info("WebSocket 连接已建立")
        ws.send(json.dumps(message))
        # 启动心跳 Ping 线程
        ping_thread = threading.Thread(target=send_ping, args=(ws,))
        ping_thread.daemon = True
        ping_thread.start()

    def on_message(ws, msg):
        logging.info(f"收到消息: {msg}")

    def on_error(ws, err):
        logging.info(f"发生错误: {err}")

    def on_close(ws, close_status_code, close_msg):
        global is_connection_closed
        is_connection_closed = True
        logging.info("WebSocket 连接已关闭，正在尝试重连...")
        threading.Thread(target=send_wss_message, args=(wss_url, message)).start()

    ws = websocket.WebSocketApp(wss_url,
                                on_open=on_open,
                                on_message=on_message,
                                on_error=on_error,
                                on_close=on_close)
    ws.run_forever(sslopt={"cert_reqs": ssl.CERT_REQUIRED})
