package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.util.List;

/**
 * 分页查询的方法
 * page:页码
 * pageSize:每页要查询的记录数
 */

public interface EmpService {

    //原来的方法(分页查询)
    //PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end);

    //分页查询的方法
    PageResult<Emp> page(EmpQueryParam empQueryParam);


    /**
     * 新增员工的信息
     * @param emp
     */
    void save(Emp emp);

    /**
     * 批量删除员工的信息
     * @param ids
     */
    void delete(Integer[] ids);


    /**
     * 根据id去查询员工的信息
     * @param id
     * @return
     */
    Emp getInfo(Integer id);


    /**
     * 修改(更新)员工
     *
     * @param emp
     */
    void update(Emp emp);


    /**
     * 查询所有员工
     * @return
     */
    List<Emp> selectAll();


    /**
     * 登录
     * @param emp
     * @return
     */
    LoginInfo login(Emp emp);
}

