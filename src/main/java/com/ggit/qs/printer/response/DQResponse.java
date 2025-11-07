package com.ggit.qs.printer.response;

import java.io.Serializable;

/**
 * @author qingluo
 * @since 2025/11/6
 */
public abstract class DQResponse<T> implements Serializable {
    private String code;
    private String message;
    private T data;
    //请求唯一凭证
    private String uid;
    //原始返回信息
    private String body;
    /**
     * iv code 敏感数据加密进行aes时，有此值返回(Base64)
     */
    private String iv;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getIv() {
        return iv;
    }

    public void setIv(String iv) {
        this.iv = iv;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public String toString() {
        return "DQResponse{" +
                "code='" + code + '\'' +
                ", message='" + message + '\'' +
                ", data=" + data +
                ", iv='" + iv + '\'' +
                ", uid='" + uid + '\'' +
                ", body='" + body + '\'' +
                '}';
    }
}
