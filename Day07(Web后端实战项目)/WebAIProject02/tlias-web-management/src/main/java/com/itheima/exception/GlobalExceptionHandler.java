package com.itheima.exception;


import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DuplicateKeyException;
//先利用申明一个@RestControllerAdvice,这是一个全局异常处理器
/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    //全局异常处理器捕获方法的注解
    @ExceptionHandler
    public Result handleException(Exception e){
    log.error("程序出粗了",e);
    return  Result.error("出错了,请联系管理员");
    }

    @ExceptionHandler
    public Result handleException(BusinessException e){
        log.error("应该去删除空班级,而不是有班级的学生",e);
        return Result.error(e.getMessage());
    }

    //大体过程,当发现异常后会一层层往上报,比如当mapper层发现异常后.
    // 然后会把异常传到service层,然后service层又会传到controller层
    //然后controller层又会把异常传给前端,当然前端什么都接收不到,没有什么反应(不是类似result的这种标准的前端响应格式)
    //为了让前端用户可以看到就是比如后端具体出现了什么问题,比如班级下面有学生,格式不正确这种
    //此时全局异常器就登场了(定义一个类,类名叫GlobalExceptionHandler,然后上面写上一个注解,@RestControllerAdvice),
    //当controller层准备,把异常往上去报的时候全局异常器RestControllerAdvice就去截胡,然后就会去使用@ExceptionHandler的方法
    //就是看具体的注解类型是什么,比如我抛的是 throw new BusinessException("你好美"),然后形参为 BusinessException e
    //就会去接收,然后,我们直接去用e.getMessage()这个方法就行,这是  BusinessException 的父类,已经定义好的方法
    //最后利用Result.error(e.getMessage())传给前端即可


    //自定义一个异常就是,如果部门下面有员工则去提示删除失败
    @ExceptionHandler
    public Result handledDeleteException(DeleteException d){
        return Result.error(d.getMessage());
    }
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){

        //Duplicate entry '18809091212' for key 'emp.phone'
        log.error("程序出错啦~", e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + " 已存在");
    }


}
