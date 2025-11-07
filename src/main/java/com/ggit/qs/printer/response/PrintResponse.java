package com.ggit.qs.printer.response;

import com.ggit.qs.printer.response.domain.PrintResultData;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author qingluo
 * @since 2025/11/6
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class PrintResponse extends DQResponse<PrintResultData> {
}
