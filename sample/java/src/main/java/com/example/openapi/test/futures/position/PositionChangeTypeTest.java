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
 * 合约交易 - 切换持仓模式
 *
 * 接口：POST /fut/v1/position/change-type
 * 认证：需要
 *
 * positionType:  CROSSED（全仓）/ ISOLATED（逐仓）
 * positionModel: DISAGGREGATION（分仓）/ MERGE（合仓）
 */
public class PositionChangeTypeTest {

    private static final Logger log = LoggerFactory.getLogger(PositionChangeTypeTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionChangeTypeTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 切换持仓模式响应 VO
     */
    public static class ChangeTypeVO {
        private String symbol;
        private String positionType;
        private String positionModel;

        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getPositionType() { return positionType; }
        public void setPositionType(String positionType) { this.positionType = positionType; }
        public String getPositionModel() { return positionModel; }
        public void setPositionModel(String positionModel) { this.positionModel = positionModel; }

        @Override
        public String toString() {
            return String.format("持仓模式 { 交易对: %s, 仓位类型: %s, 持仓模式: %s }", symbol, positionType, positionModel);
        }
    }

    /**
     * 切换持仓模式。
     *
     * @param symbol        交易对
     * @param positionType  CROSSED / ISOLATED
     * @param positionModel DISAGGREGATION / MERGE
     * @return 切换结果
     */
    public ChangeTypeVO changePositionType(String symbol, String positionType, String positionModel) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", symbol);
            params.put("positionType", positionType);
            params.put("positionModel", positionModel);
            String response = apiClient.sendPostRequest("/fut/v1/position/change-type", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<ChangeTypeVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<ChangeTypeVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                ChangeTypeVO result = apiResponse.getData();
                if (result != null) {
                    log.info("切换成功, 交易对: {}, 仓位类型: {}, 持仓模式: {}", result.getSymbol(), result.getPositionType(), result.getPositionModel());
                    log.info("{}", result);
                } else {
                    log.info("切换持仓模式成功");
                }
                return result;
            } else {
                log.error("切换持仓模式失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("切换持仓模式异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        PositionChangeTypeTest test = new PositionChangeTypeTest();
        log.info("========== 切换持仓模式 ==========");
        test.changePositionType("btc_usdt", "ISOLATED", "DISAGGREGATION");
    }
}
