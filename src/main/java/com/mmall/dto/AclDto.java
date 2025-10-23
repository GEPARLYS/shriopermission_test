package com.mmall.dto;

import com.mmall.model.SysAcl;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

/**
 * @Author j
 * @Date 2021/5/15 21:33
 * @Version 1.0
 */

@Getter
@Setter
public class AclDto extends SysAcl {
    //是否默认选中
    private boolean checked = false;
    //是否有权限操作
    private boolean hasAcl = false;
    public static AclDto adapt(SysAcl acl){
        AclDto aclDto = new AclDto();
        BeanUtils.copyProperties(acl,aclDto);
        return aclDto;
    }

}
