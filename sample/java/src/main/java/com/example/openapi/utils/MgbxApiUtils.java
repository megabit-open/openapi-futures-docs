package com.example.openapi.utils;

import org.apache.hc.client5.http.classic.methods.HttpUriRequestBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

/**
 * API 签名工具
 *
 * 提供 HMAC-SHA256 签名生成和认证头设置。
 */
public class MgbxApiUtils {

    private static final Logger log = LoggerFactory.getLogger(MgbxApiUtils.class);

    /**
     * 生成 HMAC-SHA256 签名。
     *
     * @param secretKey 密钥
     * @param data      待签名数据
     * @return 十六进制签名字符串
     */
    public static String generateSignature(String secretKey, String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);
            byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("签名生成失败", e);
        }
    }

    /**
     * 生成当前毫秒级时间戳。
     *
     * @return 时间戳字符串
     */
    public static String generateTimestamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    /**
     * 为请求添加认证头。
     *
     * 签名规则：排序后的参数 + "&timestamp=" + timestamp
     * 当参数为空时："&timestamp=" + timestamp
     *
     * @param request     HTTP 请求对象
     * @param apiKey      密钥对（格式：accessKey:secretKey）
     * @param queryString 排序后的参数字符串（key1=value1&key2=value2）
     */
    public static void addAuthHeaders(HttpUriRequestBase request, String apiKey, String queryString) {
        String[] keys = apiKey.split(":");
        String accessKey = keys[0];
        String secretKey = keys[1];

        String timestamp = generateTimestamp();

        // 签名内容 = 排序后的参数 + "&timestamp=" + timestamp
        String signContent;
        if (queryString != null && !queryString.isEmpty()) {
            signContent = queryString + "&timestamp=" + timestamp;
        } else {
            signContent = "&timestamp=" + timestamp;
        }

        String signature = generateSignature(secretKey, signContent);

        request.setHeader("X-Access-Key", accessKey);
        request.setHeader("X-Signature", signature);
        request.setHeader("X-Request-Timestamp", timestamp);
        request.setHeader("X-Request-Nonce", timestamp);

        log.debug("已添加认证头：accessKey={}, timestamp={}, signContent={}", accessKey, timestamp, signContent);
    }
}
