package com.mmall.service;

import com.mmall.beans.PageQuery;
import com.mmall.beans.PageResult;
import com.mmall.model.SysUser;
import com.mmall.param.UserParam;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/11 0:01
 * @Version 1.0
 */
public interface SysUserService {

    void save(UserParam userParam);

    void update(UserParam userParam);

    SysUser findByKeyword(String username);

    PageResult<SysUser> getPageByDeptId(int deptId, PageQuery page);

    List<SysUser> getAll();
}
