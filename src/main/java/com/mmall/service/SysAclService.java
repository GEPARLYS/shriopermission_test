package com.mmall.service;

import com.mmall.beans.PageQuery;
import com.mmall.beans.PageResult;
import com.mmall.model.SysAcl;
import com.mmall.param.AclParam;

import java.util.List;

/**
 * @Author j
 * @Date 2021/5/18 23:09
 * @Version 1.0
 */
public interface SysAclService {

    void update(AclParam aclParam);

    void save(AclParam aclParam);

    PageResult<SysAcl> getPageByAclModuleId(Integer aclModuleId, PageQuery pageQuery);
}
