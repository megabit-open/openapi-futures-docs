package com.example.openapi.test.futures.market;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.openapi.client.ApiClient;
import com.example.openapi.test.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.TreeMap;

/**
 * 合约公共接口 - 查询深度数据
 *
 * 接口：GET /fut/v1/public/q/depth
 * 认证：不需要
 */
public class DepthTest {

    private static final Logger log = LoggerFactory.getLogger(DepthTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public DepthTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 深度数据 VO
     */
    public static class DepthVO {
        private String s;
        private Long t;
        private Long u;
        private List<List<String>> b;
        private List<List<String>> a;

        public String getS() { return s; }
        public void setS(String s) { this.s = s; }
        public Long getT() { return t; }
        public void setT(Long t) { this.t = t; }
        public Long getU() { return u; }
        public void setU(Long u) { this.u = u; }
        public List<List<String>> getB() { return b; }
        public void setB(List<List<String>> b) { this.b = b; }
        public List<List<String>> getA() { return a; }
        public void setA(List<List<String>> a) { this.a = a; }

        @Override
        public String toString() {
            return String.format("深度 [%s] {\n  更新ID: %d\n  买盘档数: %d\n  卖盘档数: %d\n}",
                    s, u, b != null ? b.size() : 0, a != null ? a.size() : 0);
        }
    }

    /**
     * 查询深度数据。
     *
     * @return 深度数据对象
     */
    public DepthVO getDepth() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            params.put("level", "5");
            String response = apiClient.sendGetRequest("/fut/v1/public/q/depth", params, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<DepthVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<DepthVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                DepthVO depth = apiResponse.getData();
                log.info("交易对: {}, 更新ID: {}", depth.getS(), depth.getU());
                if (depth.getB() != null && !depth.getB().isEmpty()) {
                    log.info("买盘（共{}档）:", depth.getB().size());
                    for (List<String> bid : depth.getB()) {
                        log.info("  价格: {}, 数量: {}", bid.get(0), bid.get(1));
                    }
                }
                if (depth.getA() != null && !depth.getA().isEmpty()) {
                    log.info("卖盘（共{}档）:", depth.getA().size());
                    for (List<String> ask : depth.getA()) {
                        log.info("  价格: {}, 数量: {}", ask.get(0), ask.get(1));
                    }
                }
                return depth;
            } else {
                log.error("查询深度数据失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询深度数据异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        DepthTest test = new DepthTest();
        log.info("========== 查询深度数据 ==========");
        test.getDepth();
    }
}
