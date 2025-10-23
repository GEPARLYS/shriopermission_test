package com.mmall.beans;

import com.google.common.collect.Lists;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/12 22:27
 * @Version 1.0
 */
@Getter
@Setter
@Builder
public class PageResult<T> {
    private List<T> data = Lists.newArrayList();


    private int total = 0;
}
