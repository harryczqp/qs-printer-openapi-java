package com.ggit.qs.printer.exception;

/**
 * @author qingluo
 * @since 2025/4/2
 */
public class Exceptions {

    public static <T> T unwrapException(Throwable cause) {
        if (cause instanceof DQException) {
            throw (DQException) cause;
        } else {
            throw new DQException(cause);
        }
    }
}
