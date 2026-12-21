package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OperateLog {
    private Integer id; //ID
    private Integer operateEmpId; //操作人ID
    private LocalDateTime operateTime; //操作时间
    private String className; //操作类名
    private String methodName; //操作方法名
    private String methodParams; //操作方法参数
    private String returnValue; //操作方法返回值
    private Long costTime; //操作耗时

    //操作人姓名：不是 operate_log 表的字段，
    //是查询时用 operate_emp_id 关联 emp 表查出来的姓名，仅用于给前端展示
    private String operateEmpName;
}
