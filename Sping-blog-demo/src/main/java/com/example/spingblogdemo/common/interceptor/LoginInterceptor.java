package com.example.spingblogdemo.common.interceptor;

import com.example.spingblogdemo.common.constant.constants;
import com.example.spingblogdemo.common.util.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.bcel.classfile.Constant;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Collections;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        try {
            String userToken = request.getHeader("userToken"); // 直接写死测试
            log.info("请求方法: " + request.getMethod());
            log.info("请求URL: " + request.getRequestURL());
            log.info("Headers: " + Collections.list(request.getHeaderNames()));
            log.info("Token: " + userToken);

            if (userToken == null) {
                response.setStatus(401); // 未授权
                return false;
            }

            Claims claims = JwtUtils.parse(userToken);
            if (claims == null) {
                response.setStatus(401); // Token 无效
                return false;
            }
            return true;
        } catch (Exception e) {
            log.error("Interceptor 异常:", e);
            response.setStatus(400); // 请求错误
            return false;
        }
    }
}
