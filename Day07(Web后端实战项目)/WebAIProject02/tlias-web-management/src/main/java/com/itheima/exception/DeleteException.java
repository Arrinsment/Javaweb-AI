package com.itheima.exception;

public class DeleteException extends RuntimeException{

    //这里去自定义一个异常如果部门下面有员工则删除失败
    public DeleteException(String message) {

        super(message);
    }
}
