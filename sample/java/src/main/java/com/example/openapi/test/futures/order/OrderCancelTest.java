package com.example.openapi.test.futures.order;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import com.example.openapi.utils.MgbxApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.TreeMap;

/**
 * 合约交易 - 撤销订单
 *
 * 接口：POST /fut/v1/order/cancel
 * 认证：需要
 */
public class OrderCancelTest {

    private static final Logger log = LoggerFactory.getLogger(OrderCancelTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public OrderCancelTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 撤单响应 VO
     */
    public static class CancelOrderVO {
        private String orderId;
        private String symbol;
        private String state;

        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }

        @Override
        public String toString() {
            return String.format("撤单结果 [%s] { 交易对: %s, 状态: %s }", orderId, symbol, state);
        }
    }

    /**
     * 撤销订单。
     *
     * @param orderId 订单 ID
     * @return 撤单响应对象
     */
    public CancelOrderVO cancelOrder(String orderId) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("orderId", orderId);
            String response = apiClient.sendPostRequest("/fut/v1/order/cancel", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<CancelOrderVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<CancelOrderVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                CancelOrderVO result = apiResponse.getData();
                if (result != null) {
                    log.info("撤单成功, 订单ID: {}, 状态: {}", result.getOrderId(), result.getState());
                    log.info("{}", result);
                } else {
                    log.info("撤单成功");
                }
                return result;
            } else {
                log.error("撤单失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("撤销订单异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderCancelTest test = new OrderCancelTest();
        log.info("========== 撤销订单 ==========");
        // 替换为实际的 orderId
        test.cancelOrder("your_order_id");
    }
}
