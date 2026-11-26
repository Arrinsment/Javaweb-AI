package com.itheima.pojo.service;

import com.itheima.pojo.User;

import java.util.List;

public interface UserService {

    //-------------三层架构中的逻辑处理----------
    //Service


    //查询所有用户信息
    public abstract List<User> findAll();
}
