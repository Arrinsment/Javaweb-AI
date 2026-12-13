package com.itheima;

import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.*;
import com.aliyun.oss.common.comm.SignVersion;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;

public class Demo {
    public static void main(String[] args) throws Exception {
        // Endpoint 以北京为例，改成你自己 Bucket 对应的地域端点
        String endpoint = "https://oss-cn-beijing.aliyuncs.com";
        // 从环境变量中读取 OSS 的访问密钥（OSS_ACCESS_KEY_ID、OSS_ACCESS_KEY_SECRET）
        EnvironmentVariableCredentialsProvider credentialsProvider =
                CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();
        // Bucket 存储桶名称
        String bucketName = "java-si";
        // 文件上传到 OSS 里面的路径名称
        String objectName = "001.jpg";
        // Bucket 所在地域
        String region = "cn-beijing";

        // 客户端配置对象
        ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
        // 设置使用 V4 签名
        clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
        // 构建 OSS 客户端实例
        OSS ossClient = OSSClientBuilder.create()
                .endpoint(endpoint)
                .credentialsProvider(credentialsProvider)
                .clientConfiguration(clientBuilderConfiguration)
                .region(region)
                .build();

        try {
            // 本地文件路径，准备上传的图片
            File file = new File("C:\\image\\1.png");
            // 读取文件全部字节
            byte[] content = Files.readAllBytes(file.toPath());
            // 上传文件流到 OSS
            ossClient.putObject(bucketName, objectName, new ByteArrayInputStream(content));
        } catch (OSSException oe) {
            // OSS 服务端返回异常：请求发到了阿里云，但是服务端拒绝了
            System.out.println("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            // 客户端异常：网络不通、本地SDK问题等，请求没正常送到OSS
            System.out.println("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            // 关闭 ossClient，释放资源
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }
}