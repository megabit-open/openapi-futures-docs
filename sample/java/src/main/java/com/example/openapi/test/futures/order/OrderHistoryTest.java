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
 * 合约交易 - 查询历史订单
 *
 * 接口：GET /fut/v1/order/list-history
 * 认证：需要
 */
public class OrderHistoryTest {

    private static final Logger log = LoggerFactory.getLogger(OrderHistoryTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public OrderHistoryTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 订单 VO
     */
    public static class OrderVO {
        private String orderId;
        private String symbol;
        private String contractType;
        private String orderSide;
        private String orderType;
        private String positionSide;
        private Boolean closePosition;
        private String price;
        private String origQty;
        private String avgPrice;
        private String executedQty;
        private String marginFrozen;
        private String tradeFee;
        private String closeProfit;
        private String state;
        private Long createdTime;
        private Long updatedTime;
        private Integer leverage;

        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getContractType() { return contractType; }
        public void setContractType(String contractType) { this.contractType = contractType; }
        public String getOrderSide() { return orderSide; }
        public void setOrderSide(String orderSide) { this.orderSide = orderSide; }
        public String getOrderType() { return orderType; }
        public void setOrderType(String orderType) { this.orderType = orderType; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public Boolean getClosePosition() { return closePosition; }
        public void setClosePosition(Boolean closePosition) { this.closePosition = closePosition; }
        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }
        public String getOrigQty() { return origQty; }
        public void setOrigQty(String origQty) { this.origQty = origQty; }
        public String getAvgPrice() { return avgPrice; }
        public void setAvgPrice(String avgPrice) { this.avgPrice = avgPrice; }
        public String getExecutedQty() { return executedQty; }
        public void setExecutedQty(String executedQty) { this.executedQty = executedQty; }
        public String getMarginFrozen() { return marginFrozen; }
        public void setMarginFrozen(String marginFrozen) { this.marginFrozen = marginFrozen; }
        public String getTradeFee() { return tradeFee; }
        public void setTradeFee(String tradeFee) { this.tradeFee = tradeFee; }
        public String getCloseProfit() { return closeProfit; }
        public void setCloseProfit(String closeProfit) { this.closeProfit = closeProfit; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public Long getCreatedTime() { return createdTime; }
        public void setCreatedTime(Long createdTime) { this.createdTime = createdTime; }
        public Long getUpdatedTime() { return updatedTime; }
        public void setUpdatedTime(Long updatedTime) { this.updatedTime = updatedTime; }
        public Integer getLeverage() { return leverage; }
        public void setLeverage(Integer leverage) { this.leverage = leverage; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("[%s] %s %s %s 价格:%s 数量:%s 已成交:%s 状态:%s 时间:%s",
                    orderId, symbol, orderSide, positionSide, price, origQty, executedQty, state,
                    createdTime != null ? sdf.format(new Date(createdTime)) : "N/A");
        }
    }

    /**
     * 查询历史订单。
     *
     * @return 历史订单列表
     */
    public List<OrderVO> getOrderHistory() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/order/list-history", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<OrderVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<OrderVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<OrderVO> orders = apiResponse.getData();
                log.info("共 {} 条历史订单", orders != null ? orders.size() : 0);
                if (orders != null) {
                    for (OrderVO order : orders) {
                        log.info("订单ID: {}, 交易对: {}, 方向: {} {}, 价格: {}, 已成交: {}, 状态: {}",
                                order.getOrderId(), order.getSymbol(), order.getOrderSide(),
                                order.getPositionSide(), order.getPrice(), order.getExecutedQty(), order.getState());
                    }
                }
                return orders;
            } else {
                log.error("查询历史订单失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询历史订单异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderHistoryTest test = new OrderHistoryTest();
        log.info("========== 查询历史订单 ==========");
        test.getOrderHistory();
    }
}
