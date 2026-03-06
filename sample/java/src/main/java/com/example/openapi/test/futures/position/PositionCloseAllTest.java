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
 * 合约交易 - 一键平仓
 *
 * 接口：POST /fut/v1/position/close-all
 * 认证：需要
 */
public class PositionCloseAllTest {

    private static final Logger log = LoggerFactory.getLogger(PositionCloseAllTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";
    private static final String ACCESS_KEY = "your_access_key_here";
    private static final String SECRET_KEY = "your_secret_key_here";

    private final ApiClient apiClient;

    public PositionCloseAllTest() {
        MgbxApiConfig config = new MgbxApiConfig();
        config.setBaseUrl(BASE_URL);
        config.setApiKey(ACCESS_KEY + ":" + SECRET_KEY);
        this.apiClient = new ApiClient(config);
    }

    /**
     * 一键平仓。
     *
     * @param symbol 交易对（可选，为空则平掉所有仓位）
     * @return 是否成功
     */
    public boolean closeAllPositions(String symbol) {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            if (symbol != null && !symbol.isEmpty()) {
                params.put("symbol", symbol);
            }
            String response = apiClient.sendPostRequest("/fut/v1/position/close-all", params);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<Object> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<Object>>() {}, false);

            if (apiResponse.isSuccess()) {
                log.info("一键平仓成功, 交易对: {}", symbol != null ? symbol : "全部");
                return true;
            } else {
                log.error("一键平仓失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("一键平仓异常", e);
        }
        return false;
    }

    public static void main(String[] args) {
        PositionCloseAllTest test = new PositionCloseAllTest();
        log.info("========== 一键平仓 ==========");
        // 请谨慎使用，此操作会平掉指定交易对的所有仓位
        test.closeAllPositions("btc_usdt");
    }
}
