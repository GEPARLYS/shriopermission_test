package com.mmall.service;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/29 16:24
 * @Version 1.0
 */
public interface SysRoleAclService {
    void changeRoleAcls(Integer roleId, List<Integer> aclIdList);

}
