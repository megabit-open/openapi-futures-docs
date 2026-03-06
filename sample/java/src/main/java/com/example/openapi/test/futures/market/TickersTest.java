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

/**
 * 合约公共接口 - 查询所有交易对行情
 *
 * 接口：GET /fut/v1/public/q/tickers
 * 认证：不需要
 */
public class TickersTest {

    private static final Logger log = LoggerFactory.getLogger(TickersTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public TickersTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 行情 VO
     */
    public static class TickerVO {
        private String s;
        private String c;
        private String h;
        private String l;
        private String a;
        private String v;
        private String o;
        private String r;
        private Long t;

        public String getS() { return s; }
        public void setS(String s) { this.s = s; }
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
        public String getO() { return o; }
        public void setO(String o) { this.o = o; }
        public String getR() { return r; }
        public void setR(String r) { this.r = r; }
        public Long getT() { return t; }
        public void setT(Long t) { this.t = t; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("[%s] 最新价: %s, 涨跌幅: %s, 成交量: %s, 时间: %s",
                    s, c, r, a, t != null ? sdf.format(new Date(t)) : "N/A");
        }
    }

    /**
     * 查询所有交易对行情。
     *
     * @return 行情列表
     */
    public List<TickerVO> getAllTickers() {
        try {
            String response = apiClient.sendGetRequest("/fut/v1/public/q/tickers", null, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<List<TickerVO>> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<List<TickerVO>>>() {}, false);

            if (apiResponse.isSuccess()) {
                List<TickerVO> tickers = apiResponse.getData();
                log.info("共 {} 个交易对行情", tickers.size());
                for (TickerVO ticker : tickers) {
                    log.info("交易对: {}, 最新价: {}, 涨跌幅: {}, 成交量: {}", ticker.getS(), ticker.getC(), ticker.getR(), ticker.getA());
                }
                return tickers;
            } else {
                log.error("查询所有行情失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询所有行情异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        TickersTest test = new TickersTest();
        log.info("========== 查询所有交易对行情 ==========");
        test.getAllTickers();
    }
}
