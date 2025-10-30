package com.example.rabbitmqdemo.responses;

public class RestResponse<T> {
    private int statusCode;
    private boolean result;
    private T data;

    public RestResponse(int statusCode, boolean result, T data) {
        this.statusCode = statusCode;
        this.result = result;
        this.data = data;
    }
    public int getStatusCode() {
        return statusCode;
    }
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
    public boolean isResult() {
        return result;
    }
    public void setResult(boolean result) {
        this.result = result;
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
}
