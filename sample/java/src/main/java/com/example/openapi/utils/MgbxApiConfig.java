package com.example.openapi.utils;

/**
 * API 配置
 *
 * 保存基础地址、API 凭证和超时设置。
 */
public class MgbxApiConfig {

    /** API 基础地址 */
    private String baseUrl;

    /** API 密钥对（格式：accessKey:secretKey） */
    private String apiKey;

    /** 连接超时时间（毫秒） */
    private int connectionTimeout = 10000;

    /** 读取超时时间（毫秒） */
    private int readTimeout = 30000;

    public MgbxApiConfig() {
    }

    public MgbxApiConfig(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }
    public String getApiKey() { return apiKey; }
    public void setApiKey(String apiKey) { this.apiKey = apiKey; }
    public int getConnectionTimeout() { return connectionTimeout; }
    public void setConnectionTimeout(int connectionTimeout) { this.connectionTimeout = connectionTimeout; }
    public int getReadTimeout() { return readTimeout; }
    public void setReadTimeout(int readTimeout) { this.readTimeout = readTimeout; }
}
