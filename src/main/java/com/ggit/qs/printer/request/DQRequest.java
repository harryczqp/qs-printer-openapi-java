package com.ggit.qs.printer.request;

import com.ggit.qs.printer.DQ;
import com.ggit.qs.printer.response.DQResponse;

/**
 * @author qingluo
 * @since 2025/11/6
 */
public interface DQRequest <T extends DQResponse> {
    /**
     * 获取请求路径。 完整的请求地址为：http://host:port/ + getRequestPath()
     * @return 请求路径
     */
    String getRequestPath();

    /**
     * 获取返回结果调用返回对象
     *
     * @return 返回对象
     */
    Class<T> getResponseClass();

    DQ.RequestType getRequestType();
}
