package com.ggit.qs.printer.response.domain;

import lombok.Data;

import java.util.Date;

@Data
public class PrintResultData {

    /**
     * 打印请求ID
     */
    private long printId;


    /**
     * 当前打印机队列长度
     */
    private Integer queueSize;

    /**
     * 打印订单失效时间
     */
    private Date expireTime;

}
