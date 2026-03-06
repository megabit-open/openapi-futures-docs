package com.example.openapi.test.futures.balance;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import com.example.openapi.utils.MgbxApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

/**
 * 合约交易 - 查询资金流水
 *
 * 接口：GET /fut/v1/balance/bills
 * 认证：需要
 */
public class BalanceBillsTest {

    private static final Logger log = LoggerFactory.getLogger(BalanceBillsTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public BalanceBillsTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 资金流水 VO
     */
    public static class BalanceBillVO {
        private String id;
        private String coin;
        private String balanceType;
        private String symbol;
        private String positionId;
        private String type;
        private String amount;
        private String side;
        private String afterAmount;
        private Long createdTime;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getCoin() { return coin; }
        public void setCoin(String coin) { this.coin = coin; }
        public String getBalanceType() { return balanceType; }
        public void setBalanceType(String balanceType) { this.balanceType = balanceType; }
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public String getPositionId() { return positionId; }
        public void setPositionId(String positionId) { this.positionId = positionId; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getAmount() { return amount; }
        public void setAmount(String amount) { this.amount = amount; }
        public String getSide() { return side; }
        public void setSide(String side) { this.side = side; }
        public String getAfterAmount() { return afterAmount; }
        public void setAfterAmount(String afterAmount) { this.afterAmount = afterAmount; }
        public Long getCreatedTime() { return createdTime; }
        public void setCreatedTime(Long createdTime) { this.createdTime = createdTime; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("流水 [%s] {\n  币种: %s\n  交易对: %s\n  类型: %s\n  金额: %s\n  方向: %s\n  变更后余额: %s\n  时间: %s\n}",
                    id, coin, symbol, type, amount, side, afterAmount,
                    createdTime != null ? sdf.format(new Date(createdTime)) : "N/A");
        }
    }

    /**
     * 查询资金流水。
     *
     * @return 资金流水列表
     */
    public List<BalanceBillVO> getBalanceBills() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/balance/bills", params, true);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<BalanceBillVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<BalanceBillVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<BalanceBillVO> bills = apiResponse.getData();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                log.info("共 {} 条资金流水", bills != null ? bills.size() : 0);
                if (bills != null) {
                    for (BalanceBillVO bill : bills) {
                        log.info("ID: {}, 币种: {}, 类型: {}, 金额: {}, 余额: {}, 时间: {}",
                                bill.getId(), bill.getCoin(), bill.getType(), bill.getAmount(), bill.getAfterAmount(),
                                bill.getCreatedTime() != null ? sdf.format(new Date(bill.getCreatedTime())) : "N/A");
                    }
                }
                return bills;
            } else {
                log.error("查询资金流水失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询资金流水异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        BalanceBillsTest test = new BalanceBillsTest();
        log.info("========== 查询资金流水 ==========");
        test.getBalanceBills();
    }
}
