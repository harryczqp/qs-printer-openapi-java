package com.ggit.qs.printer;

import com.ggit.qs.printer.request.DQRequest;
import com.ggit.qs.printer.response.DQResponse;

/**
 * @author qingluo
 * @since 2025/11/6
 */
public interface DQClient {
    <T extends DQResponse<?>> T execute(DQRequest<T> request);
}
