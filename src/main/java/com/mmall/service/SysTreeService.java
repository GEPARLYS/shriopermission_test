package com.mmall.service;

import com.mmall.dto.AclModuleLevelDto;
import com.mmall.dto.DeptLevelIDto;

import java.util.List;

/**
 * @Author j
 * @Date 2021/4/27 22:34
 * @Version 1.0
 */
public interface SysTreeService {
    List<DeptLevelIDto> deptTree();

    List<AclModuleLevelDto> aclModuleTree();

    List<AclModuleLevelDto> roleTree(int roleId);

    List<AclModuleLevelDto> userAclTree(int userId);
}
