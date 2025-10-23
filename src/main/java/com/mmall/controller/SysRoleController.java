package com.mmall.controller;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mmall.common.JsonData;
import com.mmall.dto.AclModuleLevelDto;
import com.mmall.dto.DeptLevelIDto;
import com.mmall.model.SysRole;
import com.mmall.model.SysUser;
import com.mmall.param.DeptParam;
import com.mmall.param.RoleParam;
import com.mmall.service.*;
import com.mmall.util.StringUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @Author j
 * @Date 2021/5/20 0:04
 * @Version 1.0
 */
@RestController
@RequestMapping("/sys/role")
public class SysRoleController {

    @Resource
    private SysRoleService sysRoleService;
    @Resource
    private SysTreeService sysTreeService;
    @Resource
    private SysRoleAclService sysRoleAclService;
    @Resource
    private SysRoleUserService sysRoleUserService;
    @Resource
    private SysUserService sysUserService;


    @RequestMapping("/save.json")
    public JsonData saveRole(RoleParam roleParam){
        sysRoleService.save(roleParam);
        return JsonData.success();
    }

    @RequestMapping("list.json")
    public JsonData list(){

        return JsonData.success(sysRoleService.getAll());
    }


    @RequestMapping("/update.json")
    public JsonData updateRole(RoleParam roleParam){
        sysRoleService.update(roleParam);
        return JsonData.success();
    }

    @RequestMapping("/role.page")
    public ModelAndView page(){
        return new ModelAndView("role");
    }

    @RequestMapping("/roleTree.json")
    public JsonData roleTree(@RequestParam("roleId") int roleId){
        return JsonData.success(sysTreeService.roleTree(roleId));
    }

    @RequestMapping("/changeAcls.json")
    public JsonData changeAcls(@RequestParam("roleId") int roleId,@RequestParam(value = "aclIds",required = false,defaultValue = "") String aclIds){
        List<Integer> roleList = StringUtil.splitToListInt(aclIds);
        sysRoleAclService.changeRoleAcls(roleId,roleList);
        return JsonData.success();
    }

    @RequestMapping("/changeUsers.json")
    public JsonData changeUsers(@RequestParam("roleId") int roleId,@RequestParam(value = "userIds",required = false,defaultValue = "") String userIds){
        List<Integer> userList = StringUtil.splitToListInt(userIds);
        sysRoleUserService.changeRoleUsers(roleId,userList);
        return JsonData.success();

    }

    @RequestMapping("/users.json")
    public JsonData users(@RequestParam("roleId") int roleId){
        List<SysUser> selectUserList = sysRoleUserService.getListByRoleId(roleId);
        List<SysUser> allUserList = sysUserService.getAll();
        List<SysUser> unselectUserList = Lists.newArrayList();
        Set<Integer> selectedUserIdSet = selectUserList.stream().map(sysUser -> sysUser.getId()).collect(Collectors.toSet());
        for (SysUser sysUser : allUserList) {
            if (sysUser.getStatus() == 1 && !selectedUserIdSet.contains(sysUser.getId())){
                unselectUserList.add(sysUser);
            }
        }
//        selectUserList = selectUserList.stream().filter(sysUser -> sysUser.getStatus() != 1).collect(Collectors.toList());
        Map<String,List<SysUser>> map = Maps.newHashMap();
        map.put("selected",selectUserList);
        map.put("unselected",unselectUserList);
        return JsonData.success(map);
    }


}
