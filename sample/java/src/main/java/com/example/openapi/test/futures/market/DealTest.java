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
import java.util.List;
import java.util.TreeMap;

/**
 * 合约公共接口 - 查询最新成交
 *
 * 接口：GET /fut/v1/public/q/deal
 * 认证：不需要
 */
public class DealTest {

    private static final Logger log = LoggerFactory.getLogger(DealTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public DealTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 成交记录 VO
     */
    public static class DealVO {
        private Long t;
        private String s;
        private String p;
        private String a;
        private String m;

        public Long getT() { return t; }
        public void setT(Long t) { this.t = t; }
        public String getS() { return s; }
        public void setS(String s) { this.s = s; }
        public String getP() { return p; }
        public void setP(String p) { this.p = p; }
        public String getA() { return a; }
        public void setA(String a) { this.a = a; }
        public String getM() { return m; }
        public void setM(String m) { this.m = m; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("成交 [%s] 价格: %s, 数量: %s, 方向: %s, 时间: %s",
                    s, p, a, m, t != null ? sdf.format(new Date(t)) : "N/A");
        }
    }

    /**
     * 查询最新成交。
     *
     * @return 成交记录列表
     */
    public List<DealVO> getDeal() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            params.put("num", "10");
            String response = apiClient.sendGetRequest("/fut/v1/public/q/deal", params, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<DealVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<DealVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<DealVO> deals = apiResponse.getData();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                log.info("共 {} 条成交记录", deals.size());
                for (DealVO deal : deals) {
                    log.info("时间: {}, 价格: {}, 数量: {}, 方向: {}",
                            deal.getT() != null ? sdf.format(new Date(deal.getT())) : "N/A",
                            deal.getP(), deal.getA(), deal.getM());
                }
                return deals;
            } else {
                log.error("查询成交失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询成交异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        DealTest test = new DealTest();
        log.info("========== 查询最新成交 ==========");
        test.getDeal();
    }
}
