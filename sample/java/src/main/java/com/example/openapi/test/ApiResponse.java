package com.example.openapi.test;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 通用 API 响应对象。
 *
 * @param <T> 数据类型
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse<T> {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private int code;
    private String msg;
    private T data;

    /**
     * 检查 API 调用是否成功（code == 0）。
     */
    public boolean isSuccess() {
        return code == 0;
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    @Override
    public String toString() {
        return "ApiResponse{code=" + code + ", msg='" + msg + "', data=" + data + '}';
    }
}
