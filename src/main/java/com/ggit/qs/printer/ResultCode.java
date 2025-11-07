package com.ggit.qs.printer;

/**
 * @author qingluo
 * @since 2025/4/2
 */
public enum ResultCode {
    // region 本地定义
    ILLEGAL_HTTP_METHOD("5001", "非法Http方法"),

    // endregion
    ;

    public final String code;

    public final String desc;

    ResultCode(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "ResultCode{" +
                "code='" + code + '\'' +
                ", desc='" + desc + '\'' +
                "} " + super.toString();
    }
}
