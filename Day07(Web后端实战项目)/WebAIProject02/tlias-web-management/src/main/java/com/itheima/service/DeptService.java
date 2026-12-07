package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

public interface DeptService {

    /**
     *  查询所有的部门数据
     * @return
     */
    List<Dept> findAll();


    /**
     * 根据id去删除部门
     * @param id
     */
    void deleteById(Integer id);
}
