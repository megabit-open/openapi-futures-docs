package com.example.openapi.client;

import com.example.openapi.utils.MgbxApiConfig;
import com.example.openapi.utils.MgbxApiException;
import com.example.openapi.utils.MgbxApiUtils;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 合约 API 客户端
 *
 * 封装带 HMAC-SHA256 签名认证的 HTTP GET/POST 请求。
 */
public class ApiClient {

    private static final Logger log = LoggerFactory.getLogger(ApiClient.class);

    private final MgbxApiConfig config;
    private final CloseableHttpClient httpClient;

    /**
     * 创建无认证客户端（用于公共接口）。
     *
     * @param baseUrl API 基础地址
     */
    public ApiClient(String baseUrl) {
        this.config = new MgbxApiConfig();
        this.config.setBaseUrl(baseUrl);
        this.httpClient = createHttpClient(config);
    }

    /**
     * 创建带认证客户端（用于私有接口）。
     *
     * @param config 包含凭证的 API 配置
     */
    public ApiClient(MgbxApiConfig config) {
        this.config = config;
        this.httpClient = createHttpClient(config);
    }

    private CloseableHttpClient createHttpClient(MgbxApiConfig config) {
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(config.getConnectionTimeout(), TimeUnit.MILLISECONDS)
                .setResponseTimeout(config.getReadTimeout(), TimeUnit.MILLISECONDS)
                .build();
        return HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                .build();
    }

    /**
     * 发送 GET 请求。
     *
     * @param endpoint 接口路径
     * @param params   查询参数
     * @param needAuth 是否需要签名认证
     * @return 响应 JSON 字符串
     * @throws MgbxApiException 请求失败时抛出
     */
    public String sendGetRequest(String endpoint, TreeMap<String, String> params, boolean needAuth) throws MgbxApiException {
        try {
            String queryString = "";
            if (params != null && !params.isEmpty()) {
                queryString = params.entrySet().stream()
                        .map(e -> e.getKey() + "=" + e.getValue())
                        .collect(Collectors.joining("&"));
            }

            String url = config.getBaseUrl() + endpoint;
            if (!queryString.isEmpty()) {
                url += "?" + queryString;
            }

            HttpGet httpGet = new HttpGet(url);
            httpGet.setHeader("Content-Type", "application/json");

            if (needAuth) {
                MgbxApiUtils.addAuthHeaders(httpGet, config.getApiKey(), queryString);
            }

            log.info("GET {}", url);

            return httpClient.execute(httpGet, response -> {
                int status = response.getCode();
                String body = EntityUtils.toString(response.getEntity());
                log.info("响应 [{}]: {}", status, body);
                if (status < 200 || status >= 300) {
                    throw new MgbxApiException("HTTP 错误：" + status + "，响应体：" + body);
                }
                return body;
            });
        } catch (MgbxApiException e) {
            throw e;
        } catch (Exception e) {
            throw new MgbxApiException("GET 请求失败：" + e.getMessage(), e);
        }
    }

    /**
     * 发送 POST 请求（表单编码参数）。
     *
     * @param endpoint 接口路径
     * @param params   请求参数
     * @return 响应 JSON 字符串
     * @throws MgbxApiException 请求失败时抛出
     */
    public String sendPostRequest(String endpoint, TreeMap<String, String> params) throws MgbxApiException {
        try {
            String url = config.getBaseUrl() + endpoint;

            String queryString = "";
            if (params != null && !params.isEmpty()) {
                queryString = params.entrySet().stream()
                        .map(e -> e.getKey() + "=" + e.getValue())
                        .collect(Collectors.joining("&"));
            }

            HttpPost httpPost = new HttpPost(url);
            httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded");
            if (!queryString.isEmpty()) {
                httpPost.setEntity(new StringEntity(queryString, ContentType.APPLICATION_FORM_URLENCODED));
            }

            MgbxApiUtils.addAuthHeaders(httpPost, config.getApiKey(), queryString);

            log.info("POST {} body={}", url, queryString);

            return httpClient.execute(httpPost, response -> {
                int status = response.getCode();
                String body = EntityUtils.toString(response.getEntity());
                log.info("响应 [{}]: {}", status, body);
                if (status < 200 || status >= 300) {
                    throw new MgbxApiException("HTTP 错误：" + status + "，响应体：" + body);
                }
                return body;
            });
        } catch (MgbxApiException e) {
            throw e;
        } catch (Exception e) {
            throw new MgbxApiException("POST 请求失败：" + e.getMessage(), e);
        }
    }
}
