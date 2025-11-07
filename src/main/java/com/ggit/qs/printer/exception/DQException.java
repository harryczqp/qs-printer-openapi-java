package com.ggit.qs.printer.exception;


import com.ggit.qs.printer.ResultCode;

/**
 * @author qingluo
 * @since 2025/4/2
 */
public class DQException extends RuntimeException {

    private String resultCode;

    private String resultMessage;

    public DQException() {
        super();
    }
    public DQException(ResultCode resultCode) {
        super(resultCode.desc);
        this.resultCode = resultCode.code;
        this.resultMessage = resultCode.desc;
    }


    public DQException(String resultMessage) {
        super(resultMessage);
        this.resultMessage = resultMessage;
    }

    public DQException(Throwable cause) {
        super(cause);
    }

    public DQException(String resultMessage, Throwable cause) {
        super(resultMessage, cause);
        this.resultMessage = resultMessage;
    }

    public DQException(String resultCode, String resultMessage) {
        super(resultMessage);
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
    }

    public DQException(String resultCode, String resultMessage, Throwable cause) {
        super(resultMessage, cause);
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
    }

    public String getResultMessage() {
        return resultMessage;
    }

    public String getResultCode() {
        return resultCode;
    }
}
