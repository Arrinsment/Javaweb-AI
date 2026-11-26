package com.itheima.pojo.dao;

import java.util.List;

public interface UserDao {

    //定义一个接口去加载用户数据
    //默认一般都会被public abstrct修饰,所以实现类方法要去重写
    //返回值是个String泛型的list集合

    public abstract List<String> findAll();

}