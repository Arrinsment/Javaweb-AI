package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    /**
     * 班级列表数据的条件分页查询
     * @param clazzQueryParam
     * @return
     */

    //根据XML的方式去定义这个根据,名字,时间的范围SQL语句
    List<Clazz> list(ClazzQueryParam clazzQueryParam);


}
