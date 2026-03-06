package com.example.openapi.test.futures.position;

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
 * 合约交易 - 调整杠杆
 *
 * 接口：POST /fut/v1/position/adjust-leverage
 * 认证：需要
 */
public class PositionAdjustLeverageTest {

    private static final Logger log = LoggerFactory.getLogger(PositionAdjustLeverageTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionAdjustLeverageTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 调整杠杆响应 VO
     */
    public static class AdjustLeverageVO {
        private String symbol;
        private String positionSide;
        private Integer leverage;

        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public Integer getLeverage() { return leverage; }
        public void setLeverage(Integer leverage) { this.leverage = leverage; }

        @Override
        public String toString() {
            return String.format("调整杠杆 { 交易对: %s, 方向: %s, 杠杆: %sx }", symbol, positionSide, leverage);
        }
    }

    /**
     * 调整杠杆倍数。
     *
     * @param symbol       交易对
     * @param positionSide 持仓方向 LONG / SHORT
     * @param leverage     杠杆倍数
     * @return 调整结果
     */
    public AdjustLeverageVO adjustLeverage(String symbol, String positionSide, String leverage) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", symbol);
            params.put("positionSide", positionSide);
            params.put("leverage", leverage);
            String response = apiClient.sendPostRequest("/fut/v1/position/adjust-leverage", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<AdjustLeverageVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<AdjustLeverageVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                AdjustLeverageVO result = apiResponse.getData();
                if (result != null) {
                    log.info("调整杠杆成功, 交易对: {}, 方向: {}, 杠杆: {}x", result.getSymbol(), result.getPositionSide(), result.getLeverage());
                    log.info("{}", result);
                } else {
                    log.info("调整杠杆成功");
                }
                return result;
            } else {
                log.error("调整杠杆失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("调整杠杆异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        PositionAdjustLeverageTest test = new PositionAdjustLeverageTest();
        log.info("========== 调整杠杆（BTC/USDT LONG 10x）==========");
        test.adjustLeverage("btc_usdt", "LONG", "10");
    }
}
