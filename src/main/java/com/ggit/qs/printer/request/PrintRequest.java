package com.ggit.qs.printer.request;

import com.ggit.qs.printer.DQ;
import com.ggit.qs.printer.response.PrintResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author qingluo
 * @since 2025/11/6
 */
@Data
@ToString(callSuper = true)
public class PrintRequest implements DQRequest<PrintResponse> {
    /**
     * 获取请求路径。 完整的请求地址为：http://host:port/ + getRequestPath()
     *
     * @return 请求路径
     */
    @Override
    public String getRequestPath() {
        return "/print";
    }

    /**
     * 获取返回结果调用返回对象
     *
     * @return 返回对象
     */
    @Override
    public Class<PrintResponse> getResponseClass() {
        return PrintResponse.class;
    }

    @Override
    public DQ.RequestType getRequestType() {
        return DQ.RequestType.POST;
    }



    /**
     * 打印小票模板内容
     */
    private String content;

    /**
     * 播报音源
     */
    private String voice;

    /**
     * 播报语音次数，默认播报1次，不能超过3次
     */
    private Integer voicePlayTimes;

    /**
     * 多次播报语音时的间隔秒数，默认3秒
     */
    private String voicePlayInterval;

    /**
     * 打印小票张数，不传默认1， 取值范围: 1~5
     */
    private Integer copies;


    /**
     * 希望在多少秒后过期（ 120 <= s <= 3600*24 ），如果设备在此期间都没有上线或其它原因无法就绪打印，系统就放弃该笔小票的打印任务，不传默认两小时
     */
    private Integer expiresInSeconds;


    /**
     * 打印机编号
     */
    private String sn;
}
