package com.mmall.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

/**
 * @Author j
 * @Date 2021/5/12 16:09
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {

    @RequestMapping("/index.page")
    public ModelAndView index(){
        log.info("login success...");
        return new ModelAndView("admin");
    }

}
