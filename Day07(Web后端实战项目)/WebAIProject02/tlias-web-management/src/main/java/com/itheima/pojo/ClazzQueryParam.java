package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzQueryParam {


    //设置一个对象专门去接收前端传来的那些参数
    private  String  name;
    //利用 @DateTimeFormat,把前端传过来的URL地址 关于时间的字符串转换为LocalData对象
    //额外补充一句RL 上这一串 name=张&gender=1&begin=2007-09-01……，全部都是字符串。
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate  end;
    private  Integer page;
    private  Integer pageSize;

}
