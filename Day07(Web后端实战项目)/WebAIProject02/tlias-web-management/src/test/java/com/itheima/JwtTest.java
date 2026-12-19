package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    //**JWT 令牌 - 介绍**
    //
    //- 全称：JSON Web Token（[https://jwt.io/](https://jwt.io/)）
    //- 定义了一种简洁的、自包含的格式，用于在通信双方以 json 数据格式安全的传输信息。
    //组成：
    //- 第一部分：Header（头），记录令牌类型、签名算法等。 例如：`{"alg":"HS256","type":"JWT"}`
    //- 第二部分：Payload（有效载荷），携带一些自定义信息、默认信息,有效期等。 例如：`{"id":"1","username":"Tom"}`
    //- 第三部分：Signature（签名），防止 Token 被篡改、确保安全性。将 header、payload 融入，并加入指定秘钥，通过指定签名算法计算而来。
    //eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc5NzY2NDg4NH0.3TMBrT_YxQQl7d7flM2saCkZN_Q6QrJ_ha6khixkB_s
    //然后这前2个部分是用点去分隔开的,你得到令牌之后可以自己去,把前2个部分利用base64格式解析出来,最后一个部分不是基于64违纪
    //{"alg":"HS256"} 这是第一个部分基于base64 解析出来得到的
    //{"id":1,"username":"admin","exp":1797664884} 这是第二个部分基于base64 得到的
    //我们主要去关注第二个部分,就是与 自定义有关的部分即可

    //然后值得注意的是:那串字符串里，唯一拿不到的就是你设的密钥（比如"itheima" 的 base64 格式`aXRoZWltYQ）。：

    /**
     * 生成JWT令牌 - Jwts.builder()
     */
    @Test
    public void testGenerateJwt(){

        Map<String, Object> dataMap = new HashMap<>();   // 想赛进令牌的自定义数据
        dataMap.put("id", 1);
        dataMap.put("username", "admin");

        String jwt = Jwts.builder()                      // 进行Jwt的令牌的构建,采用链式编程的形式

                //生成Jwt令牌的第一个部分
                //这个先去利用signWith里面(a,b) a去指定一个签名算法,b去指定一个密钥(base64格式的,可以自己去网站上去转化)
                //这里是 HS256 算法 + 密钥（这串是 base64 编码的 "itheima" 的格式）
                .signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==")


                //JWT令牌的第二个部分就是包括这个
                //生成Jwt令牌的第二个部分
                .addClaims(dataMap)// 自定义内容
                //Jwt令牌的第三个部分
                //(Expiration 期满,截止) 过期时刻 = 现在 + 1小时（毫秒）,这里是去设置这个令牌的到期时间
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))

                //把刚刚设置好三个部分的进行组装,然后生成令牌
                .compact();
        System.out.println(jwt);//eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc5NzY2NDg4NH0.3TMBrT_YxQQl7d7flM2saCkZN_Q6QrJ_ha6khixkB_s
    }



    /**
     * 解析JWT令牌
     */
    @Test
    public void testParseJWT(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc5NzY2NDg4NH0.3TMBrT_YxQQl7d7flM2saCkZN_Q6QrJ_ha6khixkB_s";
        Claims claims = Jwts.parser()
                //指定秘钥
                .setSigningKey("aXRoZWltYQ==")
                //解析令牌
                .parseClaimsJws(token)
                //获取自定义信息
                .getBody();
        System.out.println(claims);//{id=1, username=admin, exp=1797664884}

    }



}
