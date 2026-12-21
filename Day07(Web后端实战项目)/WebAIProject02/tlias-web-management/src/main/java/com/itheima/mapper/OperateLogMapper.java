package com.itheima.mapper;

import com.itheima.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OperateLogMapper {

    //插入日志数据
    @Insert("insert into operate_log (operate_emp_id, operate_time, class_name, method_name, method_params, return_value, cost_time) " +
            "values (#{operateEmpId}, #{operateTime}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime});")
    public void insert(OperateLog log);

    /**
     * 查询日志列表（配合 PageHelper 实现分页）
     *
     * SQL 说明：
     * - o.* ：operate_log 表的所有字段，下划线列名靠驼峰映射自动对上属性
     * - left join emp：用操作人ID关联员工表，把操作人姓名一起查出来
     *   （用 left join 而不是内连接：就算员工被删了，日志也还能查出来，只是姓名为 null）
     * - e.name operateEmpName：给姓名列起别名，直接对上实体里的 operateEmpName 属性
     * - order by o.operate_time desc：最新的操作排在最前面
     *
     * 注意：SQL 末尾不能加分号，PageHelper 要在后面拼接 limit 分页语句
     */
    @Select("select o.*, e.name operateEmpName from operate_log o " +
            "left join emp e on o.operate_emp_id = e.id " +
            "order by o.operate_time desc")
    List<OperateLog> list();

}
