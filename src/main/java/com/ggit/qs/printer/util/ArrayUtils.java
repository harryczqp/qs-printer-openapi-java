package com.ggit.qs.printer.util;

/**
 * 数组工具类
 * @author qingluo
 **/
public final class ArrayUtils {
    
    private ArrayUtils() {
        throw new UnsupportedOperationException("ArrayUtils");
    }
    
    public static boolean isEmpty(Object[] array) {
        return array == null || array.length == 0;
    }
}
