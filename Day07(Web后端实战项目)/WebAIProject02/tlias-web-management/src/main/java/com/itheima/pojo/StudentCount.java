package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentCount {
    List<String> clazzList;//班级名称
    List<Long> dataList;//班级人数,这里一般我们都写成的是Long类型的
}

