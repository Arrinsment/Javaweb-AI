package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {

    //设置一个对象专门去接收前端传来的那些参数(queryString)
    private  String  name;
    private  Integer degree;
    private  Integer clazzId;
    private  Integer  page=1;
    private  Integer  pageSize=10;
}
