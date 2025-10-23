package com.mmall.service;

import com.mmall.model.SysUser;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/29 16:26
 * @Version 1.0
 */
public interface SysRoleUserService {
    List<SysUser> getListByRoleId(int roleId);

    void changeRoleUsers(int roleId, List<Integer> userIds);

}
