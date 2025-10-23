package com.mmall.controller;

import com.mmall.common.ApplicationContextHelper;
import com.mmall.common.JsonData;
import com.mmall.dao.SysAclModuleMapper;
import com.mmall.exception.ParamException;
import com.mmall.exception.PermissionException;
import com.mmall.model.SysAclModule;
import com.mmall.param.TestVo;
import com.mmall.util.BeanValidator;
import com.mmall.util.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.MapUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @Author j
 * @Date 2021/4/25 10:59
 * @Version 1.0
 */
@RestController
@RequestMapping("/test")
@Slf4j
public class TestController {

    @RequestMapping("/hello.json")
    public JsonData hello(){
        log.info("hello");
        throw new RuntimeException("test Exception");
//        return JsonData.success("hello permission");
    }

    @RequestMapping("/validate.json")
    public JsonData validate(TestVo testVo) throws ParamException {
        log.info("validate");
//        try{
//            Map<String,String> map = BeanValidator.validate(testVo);
//            if (MapUtils.isNotEmpty(map)){
//                for (Map.Entry<String,String> entry : map.entrySet()){
//                    log.info("{}->{}",entry.getKey(),entry.getValue());
//                }
//            }
//        }catch(Exception e){
//
//        }
        SysAclModuleMapper moduleMapper = ApplicationContextHelper.popBean(SysAclModuleMapper.class);
        SysAclModule module = moduleMapper.selectByPrimaryKey(1);
        log.info(JsonMapper.obj2String(module));
//        throw new RuntimeException("test validate");
        BeanValidator.check(testVo);
        return JsonData.success("test validate");
    }

}
