package com.ggit.qs.printer.util;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.ggit.qs.printer.exception.DQException;

import java.lang.reflect.Field;

/**
 * 请求参数字段元数据
 *
 * @author qingluo
 **/
public class FieldMetadata {
    
    private final Field field;
    
    private final String paramName;
    
    public FieldMetadata(Field field) {
        this.field = field;
        this.paramName = initParamName(field);
    }
    
    private String initParamName(Field field) {
        final String nameInMap = field.isAnnotationPresent(JsonProperty.class) ? field.getAnnotation(JsonProperty.class).value() : "";
        return StringUtils.isEmpty(nameInMap) ? field.getName() : nameInMap;
    }
    
    public String getParamName() {
        return paramName;
    }
    
    public String getValue(Object obj) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return StringUtils.getStringVal(field.get(obj));
        } catch (IllegalAccessException e) {
            throw new DQException(e);
        }
    }
}
