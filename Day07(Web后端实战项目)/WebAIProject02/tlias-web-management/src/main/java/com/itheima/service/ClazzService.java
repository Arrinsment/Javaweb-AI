package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    /**
     * 分页查询
     * @param clazzQueryParam
     * @return
     */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /**
     * 增加班级
     */
    void save(Clazz clazz);

    Clazz getInfo(Integer id);

    /**
     * 更新班级
     * @param clazz
     */
    void update(Clazz clazz);

    /**
     * 删除班级
     * @param id
     */
    void delete(Integer id);

    /**
     * 查询班级
     * @return
     */
    List<Clazz> selecet();
}
