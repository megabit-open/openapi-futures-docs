package com.example.openapi.test.futures.entrust;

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
 * 合约交易 - 创建止盈止损委托
 *
 * 接口：POST /fut/v1/entrust/create-profit
 * 认证：需要
 */
public class EntrustCreateProfitTest {

    private static final Logger log = LoggerFactory.getLogger(EntrustCreateProfitTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public EntrustCreateProfitTest() {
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
        private String isolatedMargin;
        private String triggerPrice;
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
        public String getIsolatedMargin() { return isolatedMargin; }
        public void setIsolatedMargin(String isolatedMargin) { this.isolatedMargin = isolatedMargin; }
        public String getTriggerPrice() { return triggerPrice; }
        public void setTriggerPrice(String triggerPrice) { this.triggerPrice = triggerPrice; }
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
            return String.format("止盈止损 [%s] {\n  交易对: %s\n  持仓ID: %s\n  方向: %s\n  止盈价: %s\n  止损价: %s\n  数量: %s\n  状态: %s\n}",
                    profitId, symbol, positionId, positionSide, triggerProfitPrice, triggerStopPrice, origQty, state);
        }
    }

    /**
     * 创建止盈止损委托。
     *
     * @param symbol             交易对
     * @param positionId         持仓 ID
     * @param origQty            委托数量
     * @param triggerProfitPrice 止盈触发价格（可选）
     * @param triggerStopPrice   止损触发价格（可选）
     * @return 委托结果
     */
    public ProfitEntrustVO createProfitEntrust(String symbol, String positionId, String origQty,
                                                String triggerProfitPrice, String triggerStopPrice) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", symbol);
            params.put("positionId", positionId);
            params.put("origQty", origQty);
            if (triggerProfitPrice != null) {
                params.put("triggerProfitPrice", triggerProfitPrice);
            }
            if (triggerStopPrice != null) {
                params.put("triggerStopPrice", triggerStopPrice);
            }
            String response = apiClient.sendPostRequest("/fut/v1/entrust/create-profit", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<ProfitEntrustVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<ProfitEntrustVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                ProfitEntrustVO result = apiResponse.getData();
                if (result != null) {
                    log.info("创建止盈止损成功, ID: {}, 交易对: {}, 止盈价: {}, 止损价: {}",
                            result.getProfitId(), result.getSymbol(), result.getTriggerProfitPrice(), result.getTriggerStopPrice());
                    log.info("{}", result);
                } else {
                    log.info("创建止盈止损委托成功");
                }
                return result;
            } else {
                log.error("创建止盈止损失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("创建止盈止损异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        EntrustCreateProfitTest test = new EntrustCreateProfitTest();
        log.info("========== 创建止盈止损委托 ==========");
        // 替换为实际的 positionId
        test.createProfitEntrust("btc_usdt", "your_position_id", "1", "70000", "55000");
    }
}
