package com.mmall.service;

import com.mmall.model.SysAcl;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/21 22:39
 * @Version 1.0
 */
public interface SysCoreService {
    List<SysAcl> getCurrentUserAclList();

    List<SysAcl> getRoleAclList(int roleId);

    List<SysAcl> getUserAclList(int userId);

    boolean hasUrlAcl(String url);
}
