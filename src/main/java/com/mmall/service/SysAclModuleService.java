package com.mmall.service;

import com.mmall.param.AclModuleParam;

/**
 * @Author j
 * @Date 2021/5/14 21:59
 * @Version 1.0
 */
public interface SysAclModuleService {
    void save(AclModuleParam aclModuleParam);

    void update(AclModuleParam aclModuleParam);

    void delete(int aclModuleId);
}
