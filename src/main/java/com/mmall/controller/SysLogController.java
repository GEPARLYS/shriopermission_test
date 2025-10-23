package com.mmall.controller;

import com.mmall.beans.PageQuery;
import com.mmall.common.JsonData;
import com.mmall.param.SearchLogParam;
import com.mmall.service.SysLogService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;

/**
 * @Author j
 * @Date 2021/7/8 9:43
 * @Version 1.0
 */
@RestController
@RequestMapping("/sys/log")
public class SysLogController {

    @Resource
    private SysLogService sysLogService;

    @RequestMapping("/log.page")
    public ModelAndView page(){
        return new ModelAndView("log");
    }

    @RequestMapping("/page.json")
    public JsonData searchLog(SearchLogParam searchLogParam, PageQuery pageQuery){
        return JsonData.success(sysLogService.searchPageList(searchLogParam,pageQuery));
    }


    @RequestMapping("/recover.json")
    public JsonData recover(@RequestParam("id") int id){
        sysLogService.recover(id);
        return JsonData.success();
    }
}
