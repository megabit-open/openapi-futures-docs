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
import java.util.TreeMap;

/**
 * 合约交易 - 查询订单详情
 *
 * 接口：GET /fut/v1/order/detail
 * 认证：需要
 */
public class OrderDetailTest {

    private static final Logger log = LoggerFactory.getLogger(OrderDetailTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public OrderDetailTest() {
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
        private String triggerProfitPrice;
        private String triggerStopPrice;
        private String sourceId;
        private Boolean forceClose;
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
        public String getTriggerProfitPrice() { return triggerProfitPrice; }
        public void setTriggerProfitPrice(String triggerProfitPrice) { this.triggerProfitPrice = triggerProfitPrice; }
        public String getTriggerStopPrice() { return triggerStopPrice; }
        public void setTriggerStopPrice(String triggerStopPrice) { this.triggerStopPrice = triggerStopPrice; }
        public String getSourceId() { return sourceId; }
        public void setSourceId(String sourceId) { this.sourceId = sourceId; }
        public Boolean getForceClose() { return forceClose; }
        public void setForceClose(Boolean forceClose) { this.forceClose = forceClose; }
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
            return String.format("订单 [%s] {\n  交易对: %s\n  方向: %s %s\n  类型: %s\n  价格: %s\n  数量: %s\n  已成交: %s\n  均价: %s\n  杠杆: %sx\n  状态: %s\n  创建时间: %s\n}",
                    orderId, symbol, orderSide, positionSide, orderType, price, origQty, executedQty, avgPrice, leverage, state,
                    createdTime != null ? sdf.format(new Date(createdTime)) : "N/A");
        }
    }

    /**
     * 查询订单详情。
     *
     * @param orderId 订单 ID
     * @return 订单详情对象
     */
    public OrderVO getOrderDetail(String orderId) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("orderId", orderId);
            String response = apiClient.sendGetRequest("/fut/v1/order/detail", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<OrderVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<OrderVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                OrderVO order = apiResponse.getData();
                if (order != null) {
                    log.info("订单ID: {}, 交易对: {}, 方向: {} {}", order.getOrderId(), order.getSymbol(), order.getOrderSide(), order.getPositionSide());
                    log.info("类型: {}, 价格: {}, 数量: {}, 已成交: {}", order.getOrderType(), order.getPrice(), order.getOrigQty(), order.getExecutedQty());
                    log.info("杠杆: {}x, 状态: {}, 手续费: {}", order.getLeverage(), order.getState(), order.getTradeFee());
                    log.info("{}", order);
                }
                return order;
            } else {
                log.error("查询订单详情失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询订单详情异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderDetailTest test = new OrderDetailTest();
        log.info("========== 查询订单详情 ==========");
        // 替换为实际的 orderId
        test.getOrderDetail("your_order_id");
    }
}
