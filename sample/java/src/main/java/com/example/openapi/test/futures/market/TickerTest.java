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
import java.util.TreeMap;

/**
 * 合约公共接口 - 查询单个交易对行情
 *
 * 接口：GET /fut/v1/public/q/ticker
 * 认证：不需要
 */
public class TickerTest {

    private static final Logger log = LoggerFactory.getLogger(TickerTest.class);

    private static final String BASE_URL = "https://open.mgbx.com";

    private final ApiClient apiClient;

    public TickerTest() {
        this.apiClient = new ApiClient(BASE_URL);
    }

    /**
     * 行情趋势 VO
     */
    public static class TickerTrendVO {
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
        private TickerTrendVO tickerTrendVo;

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
        public TickerTrendVO getTickerTrendVo() { return tickerTrendVo; }
        public void setTickerTrendVo(TickerTrendVO tickerTrendVo) { this.tickerTrendVo = tickerTrendVo; }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return String.format("行情 [%s] {\n  时间: %s\n  最新价: %s\n  开盘价: %s\n  最高价: %s\n  最低价: %s\n  成交量: %s\n  成交额: %s\n  涨跌幅: %s\n}",
                    s, t != null ? sdf.format(new Date(t)) : "N/A", c, o, h, l, a, v, r);
        }
    }

    /**
     * 查询单个交易对行情。
     *
     * @return 行情数据对象
     */
    public TickerVO getTicker() {
        try {
            TreeMap<String, String> params = new TreeMap<>();
            params.put("symbol", "btc_usdt");
            String response = apiClient.sendGetRequest("/fut/v1/public/q/ticker", params, false);
            JSONObject jsonObject = new JSONObject(response);
            ApiResponse<TickerVO> apiResponse = JSONUtil.toBean(jsonObject,
                    new TypeReference<ApiResponse<TickerVO>>() {}, false);

            if (apiResponse.isSuccess()) {
                TickerVO ticker = apiResponse.getData();
                log.info("交易对: {}, 最新价: {}, 开盘价: {}", ticker.getS(), ticker.getC(), ticker.getO());
                log.info("最高价: {}, 最低价: {}, 涨跌幅: {}", ticker.getH(), ticker.getL(), ticker.getR());
                log.info("成交量: {}, 成交额: {}", ticker.getA(), ticker.getV());
                log.info("{}", ticker);
                return ticker;
            } else {
                log.error("查询行情失败, code: {}, msg: {}", apiResponse.getCode(), apiResponse.getMsg());
            }
        } catch (Exception e) {
            log.error("查询行情异常", e);
        }
        return null;
    }

    public static void main(String[] args) {
        TickerTest test = new TickerTest();
        log.info("========== 查询单个交易对行情 ==========");
        test.getTicker();
    }
}
