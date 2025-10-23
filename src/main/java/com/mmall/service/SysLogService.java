package com.mmall.service;

import com.mmall.beans.PageQuery;
import com.mmall.beans.PageResult;
import com.mmall.model.*;
import com.mmall.param.SearchLogParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author j
 * @Date 2021/7/8 9:44
 * @Version 1.0
 */
public interface SysLogService {
    void saveDeptLog(SysDept before,SysDept after);

    void saveUserLog(SysUser before,SysUser after);

    void saveAclModuleLog(SysAclModule before,SysAclModule after);

    void saveAclLog(SysAcl before,SysAcl after);

    void saveRoleLog(SysRole before,SysRole after);

    PageResult<SysLogWithBLOBs> searchPageList(SearchLogParam searchLogParam, PageQuery pageQuery);

    void recover(int id);
}
