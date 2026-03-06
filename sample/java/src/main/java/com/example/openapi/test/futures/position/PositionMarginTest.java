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
 * 合约交易 - 调整逐仓保证金
 *
 * 接口：POST /fut/v1/position/margin
 * 认证：需要
 */
public class PositionMarginTest {

    private static final Logger log = LoggerFactory.getLogger(PositionMarginTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionMarginTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 调整保证金响应 VO
     */
    public static class MarginResultVO {
        private String symbol;
        private String positionSide;
        private String positionId;
        private String margin;
        private String type;

        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public String getPositionId() { return positionId; }
        public void setPositionId(String positionId) { this.positionId = positionId; }
        public String getMargin() { return margin; }
        public void setMargin(String margin) { this.margin = margin; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        @Override
        public String toString() {
            return String.format("调整保证金 { 交易对: %s, 方向: %s, 持仓ID: %s, 金额: %s, 类型: %s }",
                    symbol, positionSide, positionId, margin, type);
        }
    }

    /**
     * 调整逐仓保证金。
     *
     * @param symbol       交易对
     * @param positionSide 持仓方向 LONG / SHORT
     * @param positionId   持仓 ID
     * @param margin       调整金额
     * @param type         ADD（增加）/ SUB（减少）
     * @return 调整结果
     */
    public MarginResultVO adjustMargin(String symbol, String positionSide, String positionId, String margin, String type) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", symbol);
            params.put("positionSide", positionSide);
            params.put("positionId", positionId);
            params.put("margin", margin);
            params.put("type", type);
            String response = apiClient.sendPostRequest("/fut/v1/position/margin", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<MarginResultVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<MarginResultVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                MarginResultVO result = apiResponse.getData();
                if (result != null) {
                    log.info("调整保证金成功, 交易对: {}, 方向: {}, 金额: {}, 类型: {}",
                            result.getSymbol(), result.getPositionSide(), result.getMargin(), result.getType());
                    log.info("{}", result);
                } else {
                    log.info("调整保证金成功");
                }
                return result;
            } else {
                log.error("调整保证金失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("调整保证金异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        PositionMarginTest test = new PositionMarginTest();
        log.info("========== 调整逐仓保证金 ==========");
        // 替换为实际的 positionId
        test.adjustMargin("btc_usdt", "LONG", "your_position_id", "10", "ADD");
    }
}
