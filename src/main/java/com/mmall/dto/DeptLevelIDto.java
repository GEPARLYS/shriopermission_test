package com.mmall.dto;

import com.google.common.collect.Lists;
import com.mmall.model.SysDept;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

import java.util.List;

/**
 * @Author j
 * @Date 2021/4/27 22:22
 * @Version 1.0
 */

@Getter
@Setter
public class DeptLevelIDto extends SysDept {
    private List<DeptLevelIDto> deptList = Lists.newArrayList();

    public static DeptLevelIDto adapt(SysDept dept){
        DeptLevelIDto dto = new DeptLevelIDto();
        BeanUtils.copyProperties(dept,dto);
        return dto;
    }
}
