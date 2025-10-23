package com.mmall.service;

import com.mmall.param.DeptParam;

/**
 * @Author j
 * @Date 2021/4/27 21:29
 * @Version 1.0
 */
public interface SysDeptService {
    void save(DeptParam deptParam);

    void update(DeptParam deptParam);

    void delete(int id);
}
