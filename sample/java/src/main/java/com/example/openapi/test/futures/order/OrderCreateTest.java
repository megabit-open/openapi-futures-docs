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
 * 合约交易 - 创建订单示例
 *
 * 接口：POST /fut/v1/order/create
 * 认证：需要
 */
public class OrderCreateTest {

    private static final Logger log = LoggerFactory.getLogger(OrderCreateTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public OrderCreateTest() {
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
     * 构建订单请求参数。
     */
    public static class OrderRequest {
        private String symbol;
        private String orderSide;
        private String orderType;
        private String positionSide;
        private String origQty;
        private String price;
        private String leverage;

        public static OrderRequest limitLong(String symbol, String price, String qty, String leverage) {
            OrderRequest req = new OrderRequest();
            req.symbol = symbol;
            req.orderSide = "BUY";
            req.orderType = "LIMIT";
            req.positionSide = "LONG";
            req.price = price;
            req.origQty = qty;
            req.leverage = leverage;
            return req;
        }

        public static OrderRequest limitShort(String symbol, String price, String qty, String leverage) {
            OrderRequest req = new OrderRequest();
            req.symbol = symbol;
            req.orderSide = "SELL";
            req.orderType = "LIMIT";
            req.positionSide = "SHORT";
            req.price = price;
            req.origQty = qty;
            req.leverage = leverage;
            return req;
        }

        public static OrderRequest marketLong(String symbol, String qty, String leverage) {
            OrderRequest req = new OrderRequest();
            req.symbol = symbol;
            req.orderSide = "BUY";
            req.orderType = "MARKET";
            req.positionSide = "LONG";
            req.origQty = qty;
            req.leverage = leverage;
            return req;
        }

        public static OrderRequest marketShort(String symbol, String qty, String leverage) {
            OrderRequest req = new OrderRequest();
            req.symbol = symbol;
            req.orderSide = "SELL";
            req.orderType = "MARKET";
            req.positionSide = "SHORT";
            req.origQty = qty;
            req.leverage = leverage;
            return req;
        }

        public TreeMap<String, String> toParams() {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", symbol);
            params.put("orderSide", orderSide);
            params.put("orderType", orderType);
            params.put("positionSide", positionSide);
            params.put("origQty", origQty);
            params.put("leverage", leverage);
            if (price != null) {
                params.put("price", price);
            }
            return params;
        }

        public void validate() {
            if (symbol == null || symbol.isEmpty()) throw new IllegalArgumentException("symbol 为必填项");
            if (orderSide == null) throw new IllegalArgumentException("orderSide 为必填项");
            if (orderType == null) throw new IllegalArgumentException("orderType 为必填项");
            if (positionSide == null) throw new IllegalArgumentException("positionSide 为必填项");
            if (origQty == null) throw new IllegalArgumentException("origQty 为必填项");
            if (leverage == null) throw new IllegalArgumentException("leverage 为必填项");
            if ("LIMIT".equals(orderType) && (price == null || price.isEmpty())) {
                throw new IllegalArgumentException("限价单必须填写 price");
            }
        }
    }

    /**
     * 创建合约订单。
     *
     * @param order 订单请求
     * @return 创建的订单对象
     */
    public OrderVO createOrder(OrderRequest order) {
        order.validate();
        try {
            String response = apiClient.sendPostRequest("/fut/v1/order/create", order.toParams());
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<OrderVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<OrderVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                OrderVO orderVO = apiResponse.getData();
                if (orderVO != null) {
                    log.info("下单成功, 订单ID: {}, 交易对: {}, 方向: {} {}, 价格: {}, 数量: {}",
                            orderVO.getOrderId(), orderVO.getSymbol(), orderVO.getOrderSide(),
                            orderVO.getPositionSide(), orderVO.getPrice(), orderVO.getOrigQty());
                    log.info("{}", orderVO);
                }
                return orderVO;
            } else {
                log.error("下单失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("创建订单异常", e);
        }
        return null;
    }

    /**
     * 示例：限价做多 BTC/USDT，10 倍杠杆
     */
    public void openLongBtcUsdt() {
        OrderRequest order = OrderRequest.limitLong("btc_usdt", "60000", "1", "10");
        log.info("========== 限价做多 BTC/USDT ==========");
        createOrder(order);
    }

    /**
     * 示例：市价做空 BTC/USDT，20 倍杠杆
     */
    public void openShortBtcUsdt() {
        OrderRequest order = OrderRequest.marketShort("btc_usdt", "1", "20");
        log.info("========== 市价做空 BTC/USDT ==========");
        createOrder(order);
    }

    public static void main(String[] args) {
        OrderCreateTest test = new OrderCreateTest();
        test.openLongBtcUsdt();
        // test.openShortBtcUsdt();
    }
}
