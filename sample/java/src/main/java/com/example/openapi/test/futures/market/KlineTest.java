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
 * 合约公共接口 - 查询K线数据
 *
 * 接口：GET /fut/v1/public/q/kline
 * 认证：不需要
 */
public class KlineTest {

    private static final Logger log = LoggerFactory.getLogger(KlineTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public KlineTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * K线数据 VO
     */
    public static class KlineVO {
        private String s;
        private Long t;
        private String o;
        private String c;
        private String h;
        private String l;
        private String a;
        private String v;

        public String getS() { return s; }
        public void setS(String s) { this.s = s; }
        public Long getT() { return t; }
        public void setT(Long t) { this.t = t; }
        public String getO() { return o; }
        public void setO(String o) { this.o = o; }
        public String getC() { return c; }
        public void setC(String c) { this.c = c; }
        public String getH() { return h; }
        public void setH(String h) { this.h = h; }
        public String getL() { return l; }
        public void setL(String l) { this.l = l; }
        public String getA() { return a; }
        public void setA(String a) { this.a = a; }
        public String getV() { return v; }
        public void setV(String v) { this.v = v; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("K线 [%s] {\n  时间: %s\n  开: %s, 收: %s\n  高: %s, 低: %s\n  成交量: %s, 成交额: %s\n}",
                    s, t != null ? sdf.format(new Date(t)) : "N/A", o, c, h, l, a, v);
        }
    }

    /**
     * 查询K线数据。
     *
     * @return K线数据列表
     */
    public List<KlineVO> getKline() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            params.put("interval", "1h");
            params.put("limit", "10");
            String response = apiClient.sendGetRequest("/fut/v1/public/q/kline", params, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<KlineVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<KlineVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<KlineVO> klines = apiResponse.getData();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                log.info("共 {} 根K线", klines.size());
                for (KlineVO kline : klines) {
                    log.info("时间: {}, 开: {}, 收: {}, 高: {}, 低: {}, 成交量: {}",
                            kline.getT() != null ? sdf.format(new Date(kline.getT())) : "N/A",
                            kline.getO(), kline.getC(), kline.getH(), kline.getL(), kline.getA());
                }
                return klines;
            } else {
                log.error("查询K线失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询K线异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        KlineTest test = new KlineTest();
        log.info("========== 查询K线数据 ==========");
        test.getKline();
    }
}
