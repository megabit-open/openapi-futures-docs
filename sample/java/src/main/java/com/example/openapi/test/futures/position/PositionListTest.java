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
 * 合约交易 - 查询持仓列表
 *
 * 接口：GET /fut/v1/position/list
 * 认证：需要
 */
public class PositionListTest {

    private static final Logger log = LoggerFactory.getLogger(PositionListTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionListTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 止盈止损 VO
     */
    public static class ProfitVO {
        private String profitId;
        private String profitPrice;
        private String stopPrice;
        private String triggerPriceType;

        public String getProfitId() { return profitId; }
        public void setProfitId(String profitId) { this.profitId = profitId; }
        public String getProfitPrice() { return profitPrice; }
        public void setProfitPrice(String profitPrice) { this.profitPrice = profitPrice; }
        public String getStopPrice() { return stopPrice; }
        public void setStopPrice(String stopPrice) { this.stopPrice = stopPrice; }
        public String getTriggerPriceType() { return triggerPriceType; }
        public void setTriggerPriceType(String triggerPriceType) { this.triggerPriceType = triggerPriceType; }
    }

    /**
     * 持仓 VO
     */
    public static class PositionVO {
        private String symbol;
        private String positionId;
        private String contractType;
        private String balanceType;
        private String positionType;
        private String positionSide;
        private String positionModel;
        private String underlyingType;
        private String positionSize;
        private String closeOrderSize;
        private String availableCloseSize;
        private String entryPrice;
        private String isolatedMargin;
        private String openOrderMarginFrozen;
        private String realizedProfit;
        private Boolean autoMargin;
        private Integer leverage;
        private Long updatedTime;
        private String unsettledProfit;
        private ProfitVO profit;

        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getPositionId() { return positionId; }
        public void setPositionId(String positionId) { this.positionId = positionId; }
        public String getContractType() { return contractType; }
        public void setContractType(String contractType) { this.contractType = contractType; }
        public String getBalanceType() { return balanceType; }
        public void setBalanceType(String balanceType) { this.balanceType = balanceType; }
        public String getPositionType() { return positionType; }
        public void setPositionType(String positionType) { this.positionType = positionType; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public String getPositionModel() { return positionModel; }
        public void setPositionModel(String positionModel) { this.positionModel = positionModel; }
        public String getUnderlyingType() { return underlyingType; }
        public void setUnderlyingType(String underlyingType) { this.underlyingType = underlyingType; }
        public String getPositionSize() { return positionSize; }
        public void setPositionSize(String positionSize) { this.positionSize = positionSize; }
        public String getCloseOrderSize() { return closeOrderSize; }
        public void setCloseOrderSize(String closeOrderSize) { this.closeOrderSize = closeOrderSize; }
        public String getAvailableCloseSize() { return availableCloseSize; }
        public void setAvailableCloseSize(String availableCloseSize) { this.availableCloseSize = availableCloseSize; }
        public String getEntryPrice() { return entryPrice; }
        public void setEntryPrice(String entryPrice) { this.entryPrice = entryPrice; }
        public String getIsolatedMargin() { return isolatedMargin; }
        public void setIsolatedMargin(String isolatedMargin) { this.isolatedMargin = isolatedMargin; }
        public String getOpenOrderMarginFrozen() { return openOrderMarginFrozen; }
        public void setOpenOrderMarginFrozen(String openOrderMarginFrozen) { this.openOrderMarginFrozen = openOrderMarginFrozen; }
        public String getRealizedProfit() { return realizedProfit; }
        public void setRealizedProfit(String realizedProfit) { this.realizedProfit = realizedProfit; }
        public Boolean getAutoMargin() { return autoMargin; }
        public void setAutoMargin(Boolean autoMargin) { this.autoMargin = autoMargin; }
        public Integer getLeverage() { return leverage; }
        public void setLeverage(Integer leverage) { this.leverage = leverage; }
        public Long getUpdatedTime() { return updatedTime; }
        public void setUpdatedTime(Long updatedTime) { this.updatedTime = updatedTime; }
        public String getUnsettledProfit() { return unsettledProfit; }
        public void setUnsettledProfit(String unsettledProfit) { this.unsettledProfit = unsettledProfit; }
        public ProfitVO getProfit() { return profit; }
        public void setProfit(ProfitVO profit) { this.profit = profit; }

        @Override
        public String toString() {
            return String.format("持仓 [%s] {\n  交易对: %s\n  方向: %s\n  模式: %s\n  数量: %s\n  开仓均价: %s\n  杠杆: %sx\n  保证金: %s\n  已实现盈亏: %s\n}",
                    positionId, symbol, positionSide, positionType, positionSize, entryPrice, leverage, isolatedMargin, realizedProfit);
        }
    }

    /**
     * 查询持仓列表。
     *
     * @return 持仓列表
     */
    public List<PositionVO> getPositionList() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/position/list", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<PositionVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<PositionVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<PositionVO> positions = apiResponse.getData();
                log.info("共 {} 个持仓", positions != null ? positions.size() : 0);
                if (positions != null) {
                    for (PositionVO pos : positions) {
                        log.info("交易对: {}, 持仓ID: {}, 方向: {}, 数量: {}, 开仓均价: {}, 杠杆: {}x",
                                pos.getSymbol(), pos.getPositionId(), pos.getPositionSide(),
                                pos.getPositionSize(), pos.getEntryPrice(), pos.getLeverage());
                    }
                }
                return positions;
            } else {
                log.error("查询持仓列表失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询持仓列表异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        PositionListTest test = new PositionListTest();
        log.info("========== 查询持仓列表 ==========");
        test.getPositionList();
    }
}
