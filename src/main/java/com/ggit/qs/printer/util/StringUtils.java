package com.ggit.qs.printer.util;


import com.ggit.qs.printer.DQ;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import static java.util.Objects.isNull;

/**
 * 字符串工具类
 *
 * @author qingluo
 **/
public final class StringUtils {
    
    private StringUtils() {}
    
    public static String getStringVal(Object value) {
        String val;
        if (isNull(value)) {
            val = null;
        } else if (value instanceof String) {
            val = (String) value;
        } else if (value instanceof Integer) {
            val = ((Integer) value).toString();
        } else if (value instanceof Long) {
            val = ((Long) value).toString();
        } else if (value instanceof Float) {
            val = value.toString();
        } else if (value instanceof Double) {
            val = value.toString();
        } else if (value instanceof Boolean) {
            val = ((Boolean) value).toString();
        } else if (value instanceof Date) {
            DateFormat format = new SimpleDateFormat(DQ.DEFAULT_DATE_TIME_FORMAT);
            format.setTimeZone(TimeZone.getTimeZone(DQ.DEFAULT_TIME_ZONE));
            val = format.format((Date) value);
        } else {
            val = value.toString();
        }
        return val;
    }
    
    public static boolean isEmpty(String nameInMap) {
        return nameInMap == null || nameInMap.isEmpty();
    }
}
