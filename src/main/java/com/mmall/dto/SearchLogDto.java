package com.mmall.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * @Author j
 * @Date 2021/7/10 15:02
 * @Version 1.0
 */
@Setter
@Getter
public class SearchLogDto {
    private Integer type;
    private String beforeSeg;
    private String afterSeg;
    private String operator;
    private Date fromTime;
    private Date toTime;

}
