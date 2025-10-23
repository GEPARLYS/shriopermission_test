package com.mmall.service;

import com.mmall.dto.AclModuleLevelDto;
import com.mmall.model.SysRole;
import com.mmall.model.SysUser;
import com.mmall.param.RoleParam;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/20 0:05
 * @Version 1.0
 */
public interface SysRoleService {

    void save(RoleParam roleParam);

    void update(RoleParam roleParam);

    List<SysRole> getAll();

    List<SysRole> getRoleListByUserId(int userId);

    List<SysRole> getRoleListByAclId(int aclId);

    List<SysUser> getUserListByRoleList(List<SysRole> roleList);
}
