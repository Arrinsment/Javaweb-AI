package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController

public class UploadController {

  /*
    //-------------------------------1.本地磁盘的上传方案(不推荐)----------------------------
    @PostMapping("/upload")
    public Result  upload(String name , Integer age, MultipartFile file ) throws IOException {

        //`{}`是slf4j 的占位符。
        //- 作用：后面依次传入的变量，会按顺序填进一个个 `{}` 的位置。
        log.info("接收参数:{},{},{}",name,age,file);
        //就是前端上传一个文件,后端会创建一个临时文件去暂时接收,
        // 如果我此时请求完毕,这个临时文件内容就会消失,因此我们要对文件内容进行保存

        //2.保存文件

        //2.1,获取原始的文件名
        String orginalFilename =file.getOriginalFilename();

        //2.1,新的文件名
        String extension=orginalFilename.substring(orginalFilename.lastIndexOf("."));
        //这里取讲讲这个UUID,,
        //UUID 简单说：(这里主要是为了保证上传到本地文件,文件名一定不是重复的,因为他也不知道,你这里是不是有一样的名字的)
        //全称：`Universally Unique Identifier`，全局唯一标识符。
        //作用：生成一串 16 进制的字符串，用来做唯一 ID。
        //- 规则：一共 32 个十六进制字符，用 `-` 隔开，格式 `xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx`,
        //- 特点：算法保证，几乎不会重复，不用查数据库就可以拿来当主键、文件名
        //- 在文件上传里经常用来给文件重命名，防止不同文件名字一样互相覆盖。(底层是根据当前时间去计算的所以几乎保证永远不会重复)
        String newFileName= UUID.randomUUID().toString()+extension;

        //2.2 保存文件
        //将文件转存到磁盘文件
        file.transferTo(new File("D/images/"+orginalFilename));

        //然后如果你这里上传文件超过了最大限制就去.yml,文件中重新去配置即可

        return Result.success();
    }
    */


    //-------------------------------基于阿里云的文件上传方案-----------------------------------
    //前端-->服务器发送了一张照片,服务器接收后,保存在阿里云的存储对象中,然后基于阿里云吧这个url地址返回给前端,然后前端渲染展示出来

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result uplRoad(MultipartFile file) throws Exception {

        //写个日志,先去获取文件原始名字,file.getOriginalFilename()
        log.info("文件上传: {}",file.getOriginalFilename());
        //将文件交给阿里云oss对象进行存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传oss,url: {}",url);

        return  Result.success(url);

    }

}
