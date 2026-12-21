package com.itheima.interceptor;

import com.itheima.utils.JwtUtils;
import com.itheima.utils.ThreadLocalUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录校验拦截器
 * <p>
 * 职责：
 * 1. 放行登录请求（/login）
 * 2. 校验请求头里的 JWT 令牌是否存在、是否合法
 * 3. 令牌合法时，把令牌里的员工 ID 取出来存进 ThreadLocal，供后面的 Controller / AOP 切面使用
 * 4. 请求结束后清空 ThreadLocal，避免线程复用导致 ID 串号
 */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {


    //在目标资源方法运行之前,对令牌进行一个校验，如果校验失败，则返回false，如果校验成功，则返回true
    //值得一说的是如果过滤器中要放行直接使用 return ture 即可;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;


        //1. 获取到请求路径
        String requestURI = httpRequest.getRequestURI();//URI不包括ip和端口号比如 emps/login

        //2. 判断是否是登录请求，如果路径中包含 /login，说明是登录操作，放行
        if (requestURI.contains("login")) {
            log.info("登录请求，放行{}", requestURI);
            return  true;
        }

        //3. 获取请求头中的token
        String token = httpRequest.getHeader("token");

        //4. 判断token是否存在，如果不存在，说明用户没有登录，返回错误信息(响应401状态码)
        if (token == null || token.isEmpty()) {
            log.info("token不存在，返回错误信息(响应401状态码)");
            httpResponse.setStatus(401);
            return false;
        }

        //5. 如果token存在，校验令牌，如果校验失败 -> 返回错误信息(响应401状态码)
        try {
            //解析令牌成功，取出里面的载荷（Claims 本质是一个 Map）
            Claims claims = JwtUtils.parseJwt(token);

            //登录时塞进去的 key 是 "id"，对应员工主键；登录时存的是 Integer
            //这里用 toString 再转 Integer，避免 JWT 反序列化后数字类型不一致导致强转报错
            Object idObj = claims.get("id");
            Integer empId = idObj == null ? null : Integer.valueOf(idObj.toString());

            //把员工 ID 存进当前线程的 ThreadLocal，后面切面记录日志时从这里取
            ThreadLocalUtil.setEmpId(empId);

        } catch (Exception e) {
            log.info("令牌非法，响应401");
            httpResponse.setStatus(401);
            return false;
        }

        //6. 校验通过，放行
        log.info("令牌校验通过，放行");
        return true;
    }

    /**
     * 请求完成后回调（无论接口成功还是抛异常都会执行）
     * 在这里清空 ThreadLocal，防止线程复用导致下一个请求拿到上一个人的 ID
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        ThreadLocalUtil.clear();
    }
}
