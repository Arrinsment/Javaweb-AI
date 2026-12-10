package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页结果封装类
 */
@Data

//无参构造
@NoArgsConstructor

//全参构造
@AllArgsConstructor
public class PageResult<T> {
   private long total;
   private List<T> rows;
}
