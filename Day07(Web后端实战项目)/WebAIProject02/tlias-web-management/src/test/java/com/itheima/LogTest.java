package com.itheima;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogTest {


    //这里我们要去进行日志记录
    //记录日志:定义日志记录对象Logger,记录日志
    //这里的Logger和LoggerFactory都是 org.slf4j
    //然后这里导入的包都是和SLF4,相关的,面向接口编程,方便分层解耦
    private  static final Logger log= LoggerFactory.getLogger(LogTest.class);


    @Test
    public void testLog(){

       // System.out.println(LocalDateTime.now() + " : 开始计算...");
        log.debug("开始计算");

        int sum = 0;
        int[] nums = {1, 5, 3, 2, 1, 4, 5, 4, 6, 7, 4, 34, 2, 23};
        for (int num : nums) {
            sum += num;
        }


        log.info("计算结果为: "+sum);
       // System.out.println("计算结果为: "+sum);
       // System.out.println(LocalDateTime.now() + "结束计算...");
        log.debug("结束计算");

        log.trace("trace...........");
        log.warn("warn...........");
        log.error("error......");

        //这里在这个Log的配置文件种写的有
        //<!-- 日志输出级别 -->
        //	<root level="ALL">
        //		<appender-ref ref="STDOUT" />
        //		<appender-ref ref="FILE" />
        //日志级别:trace-> debug-> info-> warn-> error
        //从左到右,日志级别,依次提高
        //只会输出,比自己日志高的(包括自己)
        //比如你把ALl换成info,只会输出info warn error


        //1．Logback日志级别有哪些，依次从低到高？
        //trace，debug，info，warn，error
        //
        //2．常用的有哪些？具体的使用场景？
        //debug：记录程序的调试信息
        //info：记录正常系统运行日志，重要信息
        //error：记录错误异常信息
    }



}
