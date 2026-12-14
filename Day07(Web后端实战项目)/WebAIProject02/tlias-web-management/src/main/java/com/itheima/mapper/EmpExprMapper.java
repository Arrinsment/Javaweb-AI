package com.itheima.mapper;

import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

//员工工作经历的接口
@Mapper
public interface EmpExprMapper {



    //批量插入:加@Param("exprList"),和XML里foreach的collection="exprList"严格对应
    void insertBatch(@Param("exprList") List<EmpExpr> exprList);

    /**
     * 批量删除员工的工作经历信息
     * @param
     */
    void deleteByEmpIds(Integer[] empIds);


}
