package com.example.openapi.test.futures.entrust;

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
 * 合约交易 - 查询止盈止损列表
 *
 * 接口：GET /fut/v1/entrust/profit-list
 * 认证：需要
 */
public class EntrustProfitListTest {

    private static final Logger log = LoggerFactory.getLogger(EntrustProfitListTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public EntrustProfitListTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 止盈止损委托 VO
     */
    public static class ProfitEntrustVO {
        private String profitId;
        private String positionId;
        private String contractType;
        private String symbol;
        private String profitType;
        private String positionType;
        private String positionSide;
        private String origQty;
        private String triggerPriceType;
        private String triggerProfitPrice;
        private String triggerStopPrice;
        private String entryPrice;
        private String positionSize;
        private String executedQty;
        private String state;
        private Long createdTime;
        private Long updatedTime;

        public String getProfitId() { return profitId; }
        public void setProfitId(String profitId) { this.profitId = profitId; }
        public String getPositionId() { return positionId; }
        public void setPositionId(String positionId) { this.positionId = positionId; }
        public String getContractType() { return contractType; }
        public void setContractType(String contractType) { this.contractType = contractType; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getProfitType() { return profitType; }
        public void setProfitType(String profitType) { this.profitType = profitType; }
        public String getPositionType() { return positionType; }
        public void setPositionType(String positionType) { this.positionType = positionType; }
        public String getPositionSide() { return positionSide; }
        public void setPositionSide(String positionSide) { this.positionSide = positionSide; }
        public String getOrigQty() { return origQty; }
        public void setOrigQty(String origQty) { this.origQty = origQty; }
        public String getTriggerPriceType() { return triggerPriceType; }
        public void setTriggerPriceType(String triggerPriceType) { this.triggerPriceType = triggerPriceType; }
        public String getTriggerProfitPrice() { return triggerProfitPrice; }
        public void setTriggerProfitPrice(String triggerProfitPrice) { this.triggerProfitPrice = triggerProfitPrice; }
        public String getTriggerStopPrice() { return triggerStopPrice; }
        public void setTriggerStopPrice(String triggerStopPrice) { this.triggerStopPrice = triggerStopPrice; }
        public String getEntryPrice() { return entryPrice; }
        public void setEntryPrice(String entryPrice) { this.entryPrice = entryPrice; }
        public String getPositionSize() { return positionSize; }
        public void setPositionSize(String positionSize) { this.positionSize = positionSize; }
        public String getExecutedQty() { return executedQty; }
        public void setExecutedQty(String executedQty) { this.executedQty = executedQty; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public Long getCreatedTime() { return createdTime; }
        public void setCreatedTime(Long createdTime) { this.createdTime = createdTime; }
        public Long getUpdatedTime() { return updatedTime; }
        public void setUpdatedTime(Long updatedTime) { this.updatedTime = updatedTime; }

        @Override
        public String toString() {
            return String.format("止盈止损 [%s] { 交易对: %s, 方向: %s, 止盈价: %s, 止损价: %s, 数量: %s, 状态: %s }",
                    profitId, symbol, positionSide, triggerProfitPrice, triggerStopPrice, origQty, state);
        }
    }

    /**
     * 查询止盈止损列表。
     *
     * @return 止盈止损列表
     */
    public List<ProfitEntrustVO> getProfitList() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/entrust/profit-list", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<ProfitEntrustVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<ProfitEntrustVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<ProfitEntrustVO> entrusts = apiResponse.getData();
                log.info("共 {} 条止盈止损委托", entrusts != null ? entrusts.size() : 0);
                if (entrusts != null) {
                    for (ProfitEntrustVO entrust : entrusts) {
                        log.info("ID: {}, 交易对: {}, 方向: {}, 止盈价: {}, 止损价: {}, 状态: {}",
                                entrust.getProfitId(), entrust.getSymbol(), entrust.getPositionSide(),
                                entrust.getTriggerProfitPrice(), entrust.getTriggerStopPrice(), entrust.getState());
                    }
                }
                return entrusts;
            } else {
                log.error("查询止盈止损列表失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询止盈止损列表异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        EntrustProfitListTest test = new EntrustProfitListTest();
        log.info("========== 查询止盈止损列表 ==========");
        test.getProfitList();
    }
}
