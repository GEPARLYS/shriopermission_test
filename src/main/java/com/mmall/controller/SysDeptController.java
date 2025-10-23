package com.mmall.controller;

import com.mmall.common.JsonData;
import com.mmall.dto.DeptLevelIDto;
import com.mmall.param.DeptParam;
import com.mmall.service.SysDeptService;
import com.mmall.service.SysTreeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author j
 * @Date 2021/4/27 21:25
 * @Version 1.0
 */
@RestController
@RequestMapping("/sys/dept")
@Slf4j
public class SysDeptController {
    @Resource
    private SysDeptService sysDeptService;
    @Resource
    private SysTreeService sysTreeService;

    @RequestMapping("/save.json")
    public JsonData saveDept(DeptParam deptParam){
        sysDeptService.save(deptParam);
        return JsonData.success();
    }

    @RequestMapping("/dept.page")
    public ModelAndView page(){
        return new ModelAndView("dept");
    }

    @RequestMapping("/tree.json")
    public JsonData tree(){
        List<DeptLevelIDto> dtoList = sysTreeService.deptTree();
        return JsonData.success(dtoList);
    }


    @RequestMapping("/update.json")
    public JsonData update(DeptParam deptParam){
         sysDeptService.update(deptParam);
        return JsonData.success();
    }

    @RequestMapping("/delete.json")
    public JsonData delete(@RequestParam("id") int id){
        sysDeptService.delete(id);
        return JsonData.success();
    }
}
