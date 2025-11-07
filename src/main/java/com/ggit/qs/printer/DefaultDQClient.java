package com.ggit.qs.printer;

import com.ggit.qs.printer.exception.DQException;
import com.ggit.qs.printer.exception.Exceptions;
import com.ggit.qs.printer.request.DQRequest;
import com.ggit.qs.printer.response.DQResponse;
import com.ggit.qs.printer.util.ArrayUtils;
import com.ggit.qs.printer.util.DQMap;
import com.ggit.qs.printer.util.FieldMetadata;
import com.ggit.qs.printer.util.JacksonUtils;
import com.ggit.qs.printer.util.ReflectionUtils;
import com.ggit.qs.printer.util.SignUtil;
import com.ggit.qs.printer.util.WebUtils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;


/**
 * @author qingluo
 * @since 2025/11/6
 */
public class DefaultDQClient implements DQClient {

    private final String serverUrl;


    /*
     * 连接超时时间，单位毫秒
     */
    private final int connectTimeoutMS;

    /*
     * 读取超时时间，单位毫秒
     */
    private final int readTimeoutMS;

    private final String appId;
    private final String appSecret;


    private static final int DEFAULT_CONNECT_TIMEOUT_MS = 3_000;
    private static final int DEFAULT_READ_TIMEOUT_MS = 10_000;
    //    private static String DEFAULT_SERVER_URL = "https://printer.juhesaas.com/openapi";
    private static String DEFAULT_SERVER_URL = "https://iot-device.trenditiot.com/openapi";


    public DefaultDQClient(String serverUrl, int connectTimeoutMS, int readTimeoutMS, String appId, String appSecret) {
        this.serverUrl = serverUrl;
        this.connectTimeoutMS = connectTimeoutMS;
        this.readTimeoutMS = readTimeoutMS;
        this.appId = appId;
        this.appSecret = appSecret;
    }

    public DefaultDQClient(String appId, String appSecret) {
        this(DEFAULT_SERVER_URL, DEFAULT_CONNECT_TIMEOUT_MS, DEFAULT_READ_TIMEOUT_MS, appId, appSecret);
    }


    @Override
    public <T extends DQResponse<?>> T execute(DQRequest<T> request) {
        try {

            final String url = serverUrl + request.getRequestPath();
            final DQMap dqMap = getOriginalRequestMap(request);

            //当前时间
            final long currentTime = System.currentTimeMillis() / 1000;
            //请求唯一标识
            final String uid = UUID.randomUUID().toString();
            //请求体
            String body = dqMap.isEmpty() ? "" : JacksonUtils.serialize(dqMap);

            // 固定参数
            final Map<String, String> headers = new LinkedHashMap<>();
            headers.put("appid", appId);
            headers.put("uid", uid);
            headers.put("stime", String.valueOf(currentTime));
            headers.put("sign", SignUtil.generateSign(uid, appId, currentTime, appSecret, body));

            //返回
            final String response;
            switch (request.getRequestType()) {
                case POST:
                    response = WebUtils.post(url, body, headers, DQ.DEFAULT_CHARSET, connectTimeoutMS, readTimeoutMS);
                    break;
                default:
                    throw new DQException(ResultCode.ILLEGAL_HTTP_METHOD);
            }

            if (Objects.isNull(response) || !response.startsWith("{")) {
                return null;
            }
            T result = JacksonUtils.toInst(response, request.getResponseClass());
            result.setBody(response);
            result.setUid(uid);
            return result;
        } catch (Exception e) {
            return Exceptions.unwrapException(e);
        }
    }

    public static <T extends DQResponse<?>> DQMap getOriginalRequestMap(DQRequest<T> request) {
        final FieldMetadata[] fieldMetadatas = ReflectionUtils.getFields(request.getClass());
        if (ArrayUtils.isEmpty(fieldMetadatas)) {
            return DQMap.empty();
        }
        final DQMap requestMap = new DQMap();
        for (FieldMetadata fieldMetadata : fieldMetadatas) {
            final String paramName = fieldMetadata.getParamName();
            final String value = fieldMetadata.getValue(request);
            if (value != null) {
                requestMap.put(paramName, value);
            }
        }
        return requestMap;

    }
}
