package com.ggit.qs.printer.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 反射工具类
 *
 * @author qingluo
 **/
public final class ReflectionUtils {

    private ReflectionUtils() {
        throw new UnsupportedOperationException("ReflectionUtils");
    }
    
    private static final ConcurrentMap<Class<?>, FieldMetadata[]> fieldCaches = new ConcurrentHashMap<>(128);
    
    /**
     * 获取类的字段元数据 不支持继承
     *
     * @param clazz 类
     * @return 字段元数据
     */
    public static FieldMetadata[] getFields(Class<?> clazz) {
        return fieldCaches.computeIfAbsent(clazz, ReflectionUtils::getFields0);
    }
    
    private static FieldMetadata[] getFields0(Class<?> clazz) {
        final Field[] declaredFields = clazz.getDeclaredFields();
        if (declaredFields.length == 0) {
            return new FieldMetadata[0];
        }
        return Arrays.stream(declaredFields)
                .filter(field -> !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()))
                .map(FieldMetadata::new)
                .toArray(FieldMetadata[]::new);
    }
}
