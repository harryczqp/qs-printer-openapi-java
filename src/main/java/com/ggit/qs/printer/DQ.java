package com.ggit.qs.printer;

/**
 * @author qingluo
 * @since 2025/11/6
 */
public class DQ {
    public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static final String DEFAULT_TIME_ZONE = "GMT+8";
    public static final String DEFAULT_CHARSET = "UTF-8";
    public static final String CONTENT_TYPE = "Content-Type";
//    public static final String CONTENT_TYPE_VALUE = "application/json;charset=UTF-8";
    public static final String CONTENT_TYPE_VALUE = "application/json";


    public enum  RequestType {
        GET,
        POST,
    }
}
