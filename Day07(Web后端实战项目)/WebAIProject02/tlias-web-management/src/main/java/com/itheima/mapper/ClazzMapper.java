package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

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


    /**
     * 去添加班级
     */
    @Insert("insert into clazz(id, name, room, begin_date, end_date, master_id, subject, create_time, update_time)"
            +"values (#{id},#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void save(Clazz clazz);


    /**
     * 根据ID去查询班级
     * @param id
     * @return
     */
    @Select("select id, name, room, begin_date, end_date, master_id, subject, create_time, " +
            "update_time from clazz where id=#{id}")
    Clazz getInfo(Integer id);

    /**
     * 根据ID去更新班级
     * @param clazz
     */
    @Update("update clazz set  name=#{name},room =#{room},begin_date=#{beginDate},end_date=#{endDate},master_id=#{masterId},subject=#{subject},update_time=#{updateTime} where id=#{id}")
    void update(Clazz clazz);

    /**
     * 根据Id去删除班级
     * @param id
     */
    @Delete("delete from clazz where id=#{id}")
    void delete(Integer id);


    /**
     * 查询所有的班级
     *
     * @return
     */
    @Select("select  * from clazz ")
    List<Clazz> select();

}
