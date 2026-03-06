package com.example.openapi.test.futures.balance;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import com.example.openapi.utils.MgbxApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * 合约交易 - 查询资产列表
 *
 * 接口：GET /fut/v1/balance/list
 * 认证：需要
 */
public class BalanceListTest {

    private static final Logger log = LoggerFactory.getLogger(BalanceListTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public BalanceListTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 资产 VO
     */
    public static class BalanceVO {
        private String coin;
        private String balanceType;
        private String walletBalance;
        private String availableBalance;
        private String openOrderMarginFrozen;
        private String isolatedMargin;
        private String crossedMargin;
        private String bonus;

        public String getCoin() { return coin; }
        public void setCoin(String coin) { this.coin = coin; }
        public String getBalanceType() { return balanceType; }
        public void setBalanceType(String balanceType) { this.balanceType = balanceType; }
        public String getWalletBalance() { return walletBalance; }
        public void setWalletBalance(String walletBalance) { this.walletBalance = walletBalance; }
        public String getAvailableBalance() { return availableBalance; }
        public void setAvailableBalance(String availableBalance) { this.availableBalance = availableBalance; }
        public String getOpenOrderMarginFrozen() { return openOrderMarginFrozen; }
        public void setOpenOrderMarginFrozen(String openOrderMarginFrozen) { this.openOrderMarginFrozen = openOrderMarginFrozen; }
        public String getIsolatedMargin() { return isolatedMargin; }
        public void setIsolatedMargin(String isolatedMargin) { this.isolatedMargin = isolatedMargin; }
        public String getCrossedMargin() { return crossedMargin; }
        public void setCrossedMargin(String crossedMargin) { this.crossedMargin = crossedMargin; }
        public String getBonus() { return bonus; }
        public void setBonus(String bonus) { this.bonus = bonus; }

        @Override
        public String toString() {
            return String.format("资产 [%s] {\n  类型: %s\n  钱包余额: %s\n  可用余额: %s\n  冻结保证金: %s\n  逐仓保证金: %s\n  全仓保证金: %s\n  赠金: %s\n}",
                    coin, balanceType, walletBalance, availableBalance, openOrderMarginFrozen, isolatedMargin, crossedMargin, bonus);
        }
    }

    /**
     * 查询资产列表。
     *
     * @return 资产列表
     */
    public List<BalanceVO> getBalanceList() {
        try {
            String response = apiClient.sendGetRequest("/fut/v1/balance/list", null, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<BalanceVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<BalanceVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<BalanceVO> balances = apiResponse.getData();
                log.info("共 {} 条资产记录", balances != null ? balances.size() : 0);
                if (balances != null) {
                    for (BalanceVO balance : balances) {
                        log.info("币种: {}, 钱包余额: {}, 可用余额: {}, 逐仓保证金: {}, 全仓保证金: {}",
                                balance.getCoin(), balance.getWalletBalance(), balance.getAvailableBalance(),
                                balance.getIsolatedMargin(), balance.getCrossedMargin());
                    }
                }
                return balances;
            } else {
                log.error("查询资产列表失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询资产列表异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        BalanceListTest test = new BalanceListTest();
        log.info("========== 查询资产列表 ==========");
        test.getBalanceList();
    }
}
