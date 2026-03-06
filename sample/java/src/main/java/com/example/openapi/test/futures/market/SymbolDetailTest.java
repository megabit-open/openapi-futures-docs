package com.example.openapi.test.futures.market;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.TreeMap;

/**
 * 合约公共接口 - 查询交易对详情
 *
 * 接口：GET /fut/v1/public/symbol/detail
 * 认证：不需要
 */
public class SymbolDetailTest {

    private static final Logger log = LoggerFactory.getLogger(SymbolDetailTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public SymbolDetailTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 交易对详情 VO
     */
    public static class SymbolDetailVO {
        private Integer id;
        private String symbol;
        private String contractType;
        private String underlyingType;
        private String contractSize;
        private Boolean tradeSwitch;
        private Integer state;
        private Integer initLeverage;
        private Integer minLeverage;
        private Integer maxLeverage;
        private String pricePrecision;
        private String quantityPrecision;
        private String minOrderVolume;
        private String maxOrderVolume;
        private String maxOpenOrderCount;
        private String maxEntrust;
        private String makerFee;
        private String takerFee;
        private String priceTick;
        private String minStepVolume;
        private String maxMarketOrderVolume;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getContractType() { return contractType; }
        public void setContractType(String contractType) { this.contractType = contractType; }
        public String getUnderlyingType() { return underlyingType; }
        public void setUnderlyingType(String underlyingType) { this.underlyingType = underlyingType; }
        public String getContractSize() { return contractSize; }
        public void setContractSize(String contractSize) { this.contractSize = contractSize; }
        public Boolean getTradeSwitch() { return tradeSwitch; }
        public void setTradeSwitch(Boolean tradeSwitch) { this.tradeSwitch = tradeSwitch; }
        public Integer getState() { return state; }
        public void setState(Integer state) { this.state = state; }
        public Integer getInitLeverage() { return initLeverage; }
        public void setInitLeverage(Integer initLeverage) { this.initLeverage = initLeverage; }
        public Integer getMinLeverage() { return minLeverage; }
        public void setMinLeverage(Integer minLeverage) { this.minLeverage = minLeverage; }
        public Integer getMaxLeverage() { return maxLeverage; }
        public void setMaxLeverage(Integer maxLeverage) { this.maxLeverage = maxLeverage; }
        public String getPricePrecision() { return pricePrecision; }
        public void setPricePrecision(String pricePrecision) { this.pricePrecision = pricePrecision; }
        public String getQuantityPrecision() { return quantityPrecision; }
        public void setQuantityPrecision(String quantityPrecision) { this.quantityPrecision = quantityPrecision; }
        public String getMinOrderVolume() { return minOrderVolume; }
        public void setMinOrderVolume(String minOrderVolume) { this.minOrderVolume = minOrderVolume; }
        public String getMaxOrderVolume() { return maxOrderVolume; }
        public void setMaxOrderVolume(String maxOrderVolume) { this.maxOrderVolume = maxOrderVolume; }
        public String getMaxOpenOrderCount() { return maxOpenOrderCount; }
        public void setMaxOpenOrderCount(String maxOpenOrderCount) { this.maxOpenOrderCount = maxOpenOrderCount; }
        public String getMaxEntrust() { return maxEntrust; }
        public void setMaxEntrust(String maxEntrust) { this.maxEntrust = maxEntrust; }
        public String getMakerFee() { return makerFee; }
        public void setMakerFee(String makerFee) { this.makerFee = makerFee; }
        public String getTakerFee() { return takerFee; }
        public void setTakerFee(String takerFee) { this.takerFee = takerFee; }
        public String getPriceTick() { return priceTick; }
        public void setPriceTick(String priceTick) { this.priceTick = priceTick; }
        public String getMinStepVolume() { return minStepVolume; }
        public void setMinStepVolume(String minStepVolume) { this.minStepVolume = minStepVolume; }
        public String getMaxMarketOrderVolume() { return maxMarketOrderVolume; }
        public void setMaxMarketOrderVolume(String maxMarketOrderVolume) { this.maxMarketOrderVolume = maxMarketOrderVolume; }

        @Override
        public String toString() {
            return String.format("交易对详情 [%s] {\n  合约类型: %s\n  标的类型: %s\n  合约面值: %s\n  初始杠杆: %sx\n  杠杆范围: %s-%sx\n  Maker手续费: %s\n  Taker手续费: %s\n  价格精度: %s\n  数量精度: %s\n  最小下单量: %s\n  最大下单量: %s\n}",
                    symbol, contractType, underlyingType, contractSize, initLeverage,
                    minLeverage, maxLeverage, makerFee, takerFee,
                    pricePrecision, quantityPrecision, minOrderVolume, maxOrderVolume);
        }
    }

    /**
     * 查询交易对详情。
     *
     * @return 交易对详情对象
     */
    public SymbolDetailVO getSymbolDetail() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/public/symbol/detail", params, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<SymbolDetailVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<SymbolDetailVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                SymbolDetailVO detail = apiResponse.getData();
                log.info("交易对: {}, 合约类型: {}, 标的类型: {}", detail.getSymbol(), detail.getContractType(), detail.getUnderlyingType());
                log.info("合约面值: {}, 初始杠杆: {}x, 杠杆范围: {}-{}x", detail.getContractSize(), detail.getInitLeverage(), detail.getMinLeverage(), detail.getMaxLeverage());
                log.info("价格精度: {}, 数量精度: {}", detail.getPricePrecision(), detail.getQuantityPrecision());
                log.info("最小下单量: {}, 最大下单量: {}", detail.getMinOrderVolume(), detail.getMaxOrderVolume());
                log.info("Maker手续费: {}, Taker手续费: {}", detail.getMakerFee(), detail.getTakerFee());
                log.info("{}", detail);
                return detail;
            } else {
                log.error("查询交易对详情失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询交易对详情异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        SymbolDetailTest test = new SymbolDetailTest();
        log.info("========== 查询交易对详情 ==========");
        test.getSymbolDetail();
    }
}
