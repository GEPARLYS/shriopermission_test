package com.mmall.beans;

import lombok.*;

import java.util.Set;

/**
 * @Author j
 * @Date 2021/5/11 22:49
 * @Version 1.0
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mail {
    private String subject;

    private String message;

    private Set<String> receivers;
}
