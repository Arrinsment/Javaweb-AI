package com.itheima.utils;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "aliyun.oss")//这个注解把application.xml的文件的关于aliyun的信息可以把他们放在这里
                                               //然后我们自己把这个类注入到IOC容器中,变成一个bean对象,然后我们直接去要用的地方去调用get方法就行
public class AliyunOSSProperties {

    private String endpoint;
    private String bucketName;
    private String region;



}
