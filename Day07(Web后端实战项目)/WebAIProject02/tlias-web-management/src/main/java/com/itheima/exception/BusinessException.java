package com.itheima.exception;

public class BusinessException extends  RuntimeException{

    //自定义一个自定义异常类
    //这里的Business是业务的意思
    public BusinessException() {
    }

    public BusinessException(String message) {
        super(message);
    }

}
