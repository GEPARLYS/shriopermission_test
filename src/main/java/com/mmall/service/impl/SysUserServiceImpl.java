package com.mmall.service.impl;

import com.google.common.base.Preconditions;
import com.mmall.beans.PageQuery;
import com.mmall.beans.PageResult;
import com.mmall.common.RequestHolder;
import com.mmall.dao.SysUserMapper;
import com.mmall.exception.ParamException;
import com.mmall.model.SysUser;
import com.mmall.param.UserParam;
import com.mmall.service.SysLogService;
import com.mmall.service.SysUserService;
import com.mmall.util.BeanValidator;
import com.mmall.util.IpUtil;
import com.mmall.util.MD5Util;
import com.mmall.util.PasswordUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @Author j
 * @Date 2021/5/11 0:00
 * @Version 1.0
 */

@Service
public class SysUserServiceImpl implements SysUserService {
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private SysLogService sysLogService;

    @Override
    public void save(UserParam userParam) {
        BeanValidator.check(userParam);
        if (checkTelephoneExist(userParam.getTelephone(),userParam.getId())){
            throw new ParamException("电话已被占用");
        }
        if (checkMailExist(userParam.getMail(),userParam.getId())){
            throw new ParamException("邮箱已被占用");
        }
        String password = PasswordUtil.randomPassword();
                password = "12345678";
        String encryptedPassword = MD5Util.encrypt(password);
        SysUser user = SysUser.builder().username(userParam.getUsername()).telephone(userParam.getTelephone()).mail(userParam.getMail())
                .password(encryptedPassword).deptId(userParam.getDeptId()).status(userParam.getStatus()).remark(userParam.getRemark()).build();
        user.setOperator(RequestHolder.getCurrentUser().getUsername());//todo
        user.setOperateIp(IpUtil.getRemoteIp(RequestHolder.getCurrentRequest()));//todo
        user.setOperateTime(new Date());

        //todo: sendEmail
        sysUserMapper.insertSelective(user);
        sysLogService.saveUserLog(null,user);
    }

    public SysUserServiceImpl() {
    }

    public void update(UserParam userParam){
        BeanValidator.check(userParam);
        if (checkTelephoneExist(userParam.getTelephone(),userParam.getId())){
            throw new ParamException("电话已被占用");
        }
        if (checkMailExist(userParam.getMail(),userParam.getId())){
            throw new ParamException("邮箱已被占用");
        }
        SysUser before = sysUserMapper.selectByPrimaryKey(userParam.getId());
        Preconditions.checkNotNull(before,"待更新用户不存在");
        SysUser after = SysUser.builder().id(userParam.getId()).username(userParam.getUsername()).telephone(userParam.getTelephone()).mail(userParam.getMail())
                .deptId(userParam.getDeptId()).status(userParam.getStatus()).remark(userParam.getRemark()).build();
        after.setOperator(RequestHolder.getCurrentUser().getUsername());//todo
        after.setOperateIp(IpUtil.getRemoteIp(RequestHolder.getCurrentRequest()));//todo
        sysUserMapper.updateByPrimaryKeySelective(after);
        sysLogService.saveUserLog(before,after);
    }

    @Override
    public SysUser findByKeyword(String keyword) {

        return sysUserMapper.findByKeyword(keyword);
    }

    public boolean checkMailExist(String mail,Integer userId){
        return sysUserMapper.countByMail(mail,userId) > 0;
    }
    public boolean checkTelephoneExist(String telephone,Integer userId){
        return sysUserMapper.countByTelephone(telephone,userId) > 0;
    }

    public PageResult<SysUser> getPageByDeptId(int deptId, PageQuery page){
        BeanValidator.check(page);
        int count = sysUserMapper.countByDeptId(deptId);
        if (count > 0){
                List<SysUser> list = sysUserMapper.getPageByDeptId(deptId, page);
            return PageResult.<SysUser>builder().total(count).data(list).build();
        }
        return PageResult.<SysUser>builder().build();
    }

    @Override
    public List<SysUser> getAll() {
        return sysUserMapper.getAll();
    }

}
