package com.example.openapi.test.futures.websocket;

import com.example.openapi.client.ApiClient;
import com.example.openapi.utils.MgbxApiConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeMap;

/**
 * 合约 WebSocket 示例
 *
 * 两个 WebSocket 连接：
 * - 行情 WS：wss://open.mgbx.com/fut/v1/ws/market（公共行情数据）
 * - 用户 WS：wss://open.mgbx.com/fut/v1/ws/user（需要 listenKey）
 */
public class WebsocketTest {

    private static final Logger log = LoggerFactory.getLogger(WebsocketTest.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final String HOST = "https://open.mgbx.com";
    private static final String WS_MARKET_URL = "wss://open.mgbx.com/fut/v1/ws/market";
    private static final String WS_USER_URL = "wss://open.mgbx.com/fut/v1/ws/user";
    private static final String LISTEN_KEY_ENDPOINT = "/fut/v1/user/listen-key";

    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    /**
     * 获取 listenKey，用于用户数据 WebSocket 认证。
     * 使用 GET 方法（参考接口文档）。
     */
    public static String getListenKey() throws Exception {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(HOST);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        ApiClient client = new ApiClient(config);

        String response = client.sendGetRequest(LISTEN_KEY_ENDPOINT, new TreeMap<>(), true);
        JsonNode root = objectMapper.readTree(response);
        String listenKey = root.path("data").asText();
        log.info("已获取 ListenKey：{}", listenKey);
        return listenKey;
    }

    /** 创建行情 WebSocket 客户端 */
    public static WebSocketClient createMarketWsClient() throws Exception {
        WebSocketClient client = new WebSocketClient(new URI(WS_MARKET_URL)) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                log.info("[行情 WS] 已连接");
            }

            @Override
            public void onMessage(String message) {
                try {
                    JsonNode json = objectMapper.readTree(message);
                    String channel = json.has("channel") ? json.get("channel").asText() : "unknown";

                    switch (channel) {
                        case "push.ticker":
                            log.info("[行情] {}", message);
                            break;
                        case "push.deep":
                        case "push.deep.full":
                            log.info("[深度] {}", message);
                            break;
                        case "push.deal":
                            log.info("[成交] {}", message);
                            break;
                        case "push.kline":
                            log.info("[K线] {}", message);
                            break;
                        case "push.mark.price":
                            log.info("[标记价格] {}", message);
                            break;
                        case "push.index.price":
                            log.info("[指数价格] {}", message);
                            break;
                        case "push.agg.ticker":
                            log.info("[聚合行情] {}", message);
                            break;
                        default:
                            log.info("[行情 WS] {}", message);
                    }
                } catch (Exception e) {
                    log.info("[行情 WS] {}", message);
                }
            }

            @Override
            public void onClose(int code, String reason, boolean remote) {
                log.info("[行情 WS] 已关闭：code={}, reason={}", code, reason);
            }

            @Override
            public void onError(Exception ex) {
                log.error("[行情 WS] 错误", ex);
            }
        };
        return client;
    }

    /** 创建用户数据 WebSocket 客户端 */
    public static WebSocketClient createUserWsClient() throws Exception {
        WebSocketClient client = new WebSocketClient(new URI(WS_USER_URL)) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                log.info("[用户 WS] 已连接");
            }

            @Override
            public void onMessage(String message) {
                try {
                    JsonNode json = objectMapper.readTree(message);
                    String channel = json.has("channel") ? json.get("channel").asText() : "unknown";

                    switch (channel) {
                        case "user.balance":
                            log.info("[余额更新] {}", message);
                            break;
                        case "user.position":
                            log.info("[持仓更新] {}", message);
                            break;
                        case "user.position.conf":
                            log.info("[持仓配置] {}", message);
                            break;
                        case "user.order":
                            log.info("[订单更新] {}", message);
                            break;
                        case "user.trade":
                            log.info("[成交更新] {}", message);
                            break;
                        default:
                            log.info("[用户 WS] {}", message);
                    }
                } catch (Exception e) {
                    log.info("[用户 WS] {}", message);
                }
            }

            @Override
            public void onClose(int code, String reason, boolean remote) {
                log.info("[用户 WS] 已关闭：code={}, reason={}", code, reason);
            }

            @Override
            public void onError(Exception ex) {
                log.error("[用户 WS] 错误", ex);
            }
        };
        return client;
    }

    // ========== 订阅方法 ==========

    /** 订阅交易对数据（行情 + 深度 + 成交） */
    public static void subSymbol(WebSocketClient ws, String symbol) {
        String msg = String.format("{\"req\":\"sub_symbol\",\"symbol\":\"%s\"}", symbol);
        ws.send(msg);
        log.info("[行情] 已订阅交易对：{}", symbol);
    }

    /** 订阅标记价格 */
    public static void subMarkPrice(WebSocketClient ws) {
        String msg = "{\"req\":\"sub_mark_price\"}";
        ws.send(msg);
        log.info("[行情] 已订阅标记价格");
    }

    /** 订阅行情数据 */
    public static void subTicker(WebSocketClient ws) {
        String msg = "{\"req\":\"sub_ticker\"}";
        ws.send(msg);
        log.info("[行情] 已订阅行情数据");
    }

    /** 订阅K线数据 */
    public static void subKline(WebSocketClient ws, String symbol, String type) {
        String msg = String.format("{\"req\":\"sub_kline\",\"symbol\":\"%s\",\"type\":\"%s\"}", symbol, type);
        ws.send(msg);
        log.info("[行情] 已订阅K线数据：{} {}", symbol, type);
    }

    /** 订阅用户数据流 */
    public static void subUser(WebSocketClient ws, String listenKey) {
        String msg = String.format("{\"req\":\"sub_user\",\"listenKey\":\"%s\"}", listenKey);
        ws.send(msg);
        log.info("[用户] 已订阅用户数据");
    }

    /** 启动心跳 ping（每 25 秒） */
    public static void startHeartbeat(WebSocketClient ws, String name) {
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (ws.isOpen()) {
                    ws.send("ping");
                    log.debug("[{}] 已发送 Ping", name);
                }
            }
        }, 0, 25000);
    }

    // ========== 示例入口 ==========

    /** 示例 1：订阅行情数据（公共接口，无需认证） */
    public static void marketExample() throws Exception {
        log.info("========== 行情 WebSocket 示例 ==========");
        WebSocketClient marketWs = createMarketWsClient();
        marketWs.connectBlocking();

        startHeartbeat(marketWs, "Market");

        subSymbol(marketWs, "btc_usdt");
        subKline(marketWs, "btc_usdt", "1m");

        Thread.sleep(60000);
        marketWs.close();
    }

    /** 示例 2：订阅用户数据（需要 listenKey） */
    public static void userExample() throws Exception {
        log.info("========== 用户数据 WebSocket 示例 ==========");

        String listenKey = getListenKey();

        WebSocketClient userWs = createUserWsClient();
        userWs.connectBlocking();

        startHeartbeat(userWs, "User");
        subUser(userWs, listenKey);

        Thread.sleep(60000);
        userWs.close();
    }

    /** 示例 3：同时订阅行情和用户数据 */
    public static void fullExample() throws Exception {
        log.info("========== 完整 WebSocket 示例（行情 + 用户）==========");

        String listenKey = getListenKey();

        WebSocketClient marketWs = createMarketWsClient();
        WebSocketClient userWs = createUserWsClient();

        marketWs.connectBlocking();
        userWs.connectBlocking();

        startHeartbeat(marketWs, "Market");
        startHeartbeat(userWs, "User");

        subSymbol(marketWs, "btc_usdt");
        subTicker(marketWs);
        subKline(marketWs, "btc_usdt", "1m");
        subMarkPrice(marketWs);

        subUser(userWs, listenKey);

        Thread.sleep(300000);
        marketWs.close();
        userWs.close();
    }

    public static void main(String[] args) throws Exception {
        marketExample();
        // userExample();
        // fullExample();
    }
}
