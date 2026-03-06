package com.example.openapi.test.futures.order;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import com.example.openapi.utils.MgbxApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

/**
 * 合约交易 - 查询成交记录
 *
 * 接口：GET /fut/v1/order/trade-list
 * 认证：需要
 */
public class OrderTradeListTest {

    private static final Logger log = LoggerFactory.getLogger(OrderTradeListTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public OrderTradeListTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 成交记录 VO
     */
    public static class OrderTradeVO {
        private String orderId;
        private String execId;
        private String symbol;
        private String orderSide;
        private String positionSide;
        private String quantity;
        private String price;
        private String fee;
        private String feeCoin;
        private Long timestamp;

        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }
        public String getExecId() { return execId; }
        public void setExecId(String execId) { this.execId = execId; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getOrderSide() { return orderSide; }
        public void setOrderSide(String orderSide) { this.orderSide = orderSide; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public String getQuantity() { return quantity; }
        public void setQuantity(String quantity) { this.quantity = quantity; }
        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }
        public String getFee() { return fee; }
        public void setFee(String fee) { this.fee = fee; }
        public String getFeeCoin() { return feeCoin; }
        public void setFeeCoin(String feeCoin) { this.feeCoin = feeCoin; }
        public Long getTimestamp() { return timestamp; }
        public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("成交 [%s] {\n  订单ID: %s\n  交易对: %s\n  方向: %s %s\n  价格: %s\n  数量: %s\n  手续费: %s %s\n  时间: %s\n}",
                    execId, orderId, symbol, orderSide, positionSide, price, quantity, fee, feeCoin,
                    timestamp != null ? sdf.format(new Date(timestamp)) : "N/A");
        }
    }

    /**
     * 查询成交记录。
     *
     * @return 成交记录列表
     */
    public List<OrderTradeVO> getTradeList() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/order/trade-list", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<OrderTradeVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<OrderTradeVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<OrderTradeVO> trades = apiResponse.getData();
                log.info("共 {} 条成交记录", trades != null ? trades.size() : 0);
                if (trades != null) {
                    for (OrderTradeVO trade : trades) {
                        log.info("成交ID: {}, 订单ID: {}, 价格: {}, 数量: {}, 手续费: {} {}",
                                trade.getExecId(), trade.getOrderId(), trade.getPrice(),
                                trade.getQuantity(), trade.getFee(), trade.getFeeCoin());
                    }
                }
                return trades;
            } else {
                log.error("查询成交记录失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询成交记录异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderTradeListTest test = new OrderTradeListTest();
        log.info("========== 查询成交记录 ==========");
        test.getTradeList();
    }
}
