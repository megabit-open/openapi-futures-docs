package com.example.openapi.test.futures.position;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import com.example.openapi.utils.MgbxApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.TreeMap;

/**
 * 合约交易 - 查询持仓配置
 *
 * 接口：GET /fut/v1/position/confs
 * 认证：需要
 */
public class PositionConfsTest {

    private static final Logger log = LoggerFactory.getLogger(PositionConfsTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionConfsTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 持仓配置 VO
     */
    public static class PositionConfVO {
        private String symbol;
        private Integer leverage;
        private String positionType;
        private String positionModel;
        private String positionSide;
        private Boolean autoMargin;

        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public Integer getLeverage() { return leverage; }
        public void setLeverage(Integer leverage) { this.leverage = leverage; }
        public String getPositionType() { return positionType; }
        public void setPositionType(String positionType) { this.positionType = positionType; }
        public String getPositionModel() { return positionModel; }
        public void setPositionModel(String positionModel) { this.positionModel = positionModel; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public Boolean getAutoMargin() { return autoMargin; }
        public void setAutoMargin(Boolean autoMargin) { this.autoMargin = autoMargin; }

        @Override
        public String toString() {
            return String.format("持仓配置 [%s] { 方向: %s, 杠杆: %sx, 仓位类型: %s, 持仓模式: %s, 自动追加: %s }",
                    symbol, positionSide, leverage, positionType, positionModel, autoMargin);
        }
    }

    /**
     * 查询持仓配置。
     *
     * @return 持仓配置列表
     */
    public List<PositionConfVO> getPositionConfs() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/position/confs", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<PositionConfVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<PositionConfVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<PositionConfVO> confs = apiResponse.getData();
                log.info("共 {} 条持仓配置", confs != null ? confs.size() : 0);
                if (confs != null) {
                    for (PositionConfVO conf : confs) {
                        log.info("交易对: {}, 方向: {}, 杠杆: {}x, 仓位类型: {}, 持仓模式: {}",
                                conf.getSymbol(), conf.getPositionSide(), conf.getLeverage(),
                                conf.getPositionType(), conf.getPositionModel());
                    }
                }
                return confs;
            } else {
                log.error("查询持仓配置失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询持仓配置异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        PositionConfsTest test = new PositionConfsTest();
        log.info("========== 查询持仓配置 ==========");
        test.getPositionConfs();
    }
}
