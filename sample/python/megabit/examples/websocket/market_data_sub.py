import logging
from megabit.lib.wss_connect import send_wss_message
from megabit.lib.env_conf import wssmarket_url


def market_data_subscription(params):
    """
    通过 WebSocket 订阅行情数据。

    :param params: 订阅消息
    """
    return send_wss_message(wssmarket_url, params)


if __name__ == '__main__':
    # 5.1.1 订阅交易对（行情 + 深度 + 成交）
    message_to_send = {
        "req": "sub_symbol",
        "symbol": "btc_usdt"
    }

    # 5.1.2 订阅标记价格
    # message_to_send = {
    #     "req": "sub_mark_price"
    # }

    # 5.1.3 订阅行情
    # message_to_send = {
    #     "req": "sub_ticker"
    # }

    # 注意：5.1.4 指数价格和 5.1.5 聚合行情是服务端主动推送的消息，
    # 订阅交易对后会自动接收，无需单独发送订阅请求。

    # 5.1.6 订阅K线数据
    # message_to_send = {
    #     "req": "sub_kline",
    #     "symbol": "btc_usdt",
    #     "type": "1h"
    # }

    market_data_subscription(message_to_send)
