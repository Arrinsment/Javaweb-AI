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


    /*
     * 根据传过来的joson格式去利用@RequestBody解析为字符串后("name":"教研部")
     * 去添加一个新的部门为教研部,这个dept记录的就是"教研部"
     * @param dept
     */
    void add(Dept dept);

    /**
     *
     * @param id
     * @return
     * 根据id去查询对象,然后返回的是单个的对象
     */
    Dept getById(Integer id);

    /**
     * 修改部门
     * @param dept
     */
    void update(Dept dept);
}
