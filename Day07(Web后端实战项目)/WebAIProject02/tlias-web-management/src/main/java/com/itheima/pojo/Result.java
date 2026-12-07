package com.itheima.pojo;

import lombok.Data;

/**
 * 后端统一返回结果
 */

@Data
public class Result {

    private Integer code; //编码：1成功，0为失败
    private String msg; //错误信息
    private Object data; //数据


    public static Result success() {
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        return result;
    }

    public static Result success(Object object) {
        Result result = new Result();
        result.data = object;
        result.code = 1;
        result.msg = "success";
        return result;
    }

    public static Result error(String msg) {
        Result result = new Result();
        result.msg = msg;
        result.code = 0;
        return result;
    }


    //static 的意思：这个方法属于 Result 这个类本身，不属于某个 Result 对象。
    //先对比两种写法：

    //如果不加 `static`：你要先 new 一个 Result 对象，才能调用方法
    //Result r = new Result();
    //r.success();

    //- 加了 static：直接用类名调用，不用自己 new
    //Result.success();
    //Result.success(user);

}
