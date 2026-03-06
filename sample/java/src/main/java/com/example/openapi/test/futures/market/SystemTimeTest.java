package com.example.openapi.test.futures.market;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 合约公共接口 - 查询服务器时间
 *
 * 接口：GET /fut/v1/public/time
 * 认证：不需要
 */
public class SystemTimeTest {

    private static final Logger log = LoggerFactory.getLogger(SystemTimeTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public SystemTimeTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 查询服务器时间。
     *
     * @return 服务器时间戳（毫秒）
     */
    public Long getSystemTime() {
        try {
            String response = apiClient.sendGetRequest("/fut/v1/public/time", null, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<Long> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<Long>>() {}, false);

            if (apiResponse.isSuccess()) {
                Long timestamp = apiResponse.getData();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                log.info("服务器时间戳: {}", timestamp);
                log.info("格式化时间: {}", sdf.format(new Date(timestamp)));
                return timestamp;
            } else {
                log.error("查询服务器时间失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询服务器时间异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        SystemTimeTest test = new SystemTimeTest();
        log.info("========== 查询服务器时间 ==========");
        test.getSystemTime();
    }
}
