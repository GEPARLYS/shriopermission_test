package com.mmall.param;

import lombok.Getter;
import lombok.Setter;

/**
 * @Author j
 * @Date 2021/7/10 14:58
 * @Version 1.0
 */

@Getter
@Setter
public class SearchLogParam {
    private Integer type;
    private String beforeSeg;
    private String afterSeg;
    private String operator;
    private String fromTime;
    private String toTime;

}
