package com.cbw.verificationcode.Controller;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.ShearCaptcha;
import com.cbw.verificationcode.model.CaptchaProperties;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Date;

@RestController
@RequestMapping("/captcha")
public class CaptchaController {
    @Autowired
    private CaptchaProperties captchaProperties;
    private final static Long time = 30*60*1000L;
    @RequestMapping("/getCaptcha")
    public void getCaptcha(HttpServletResponse response,HttpSession session) throws IOException {
        response.setContentType("image/jpeg");
        response.setHeader("Progma","No-cahce");
        //定义图形验证码的长和宽
        ShearCaptcha captcha = CaptchaUtil.createShearCaptcha(captchaProperties.getWidth(), captchaProperties.getHeight());
        String code = captcha.getCode();
        session.setAttribute(captchaProperties.getSession().getKey(),code);
        session.setAttribute(captchaProperties.getSession().getDate(),new Date());
        captcha.write(response.getOutputStream());
    }

    @RequestMapping("/check")
    public boolean check(String captcha,HttpSession session){
       if(!StringUtils.hasLength(captcha)){
           return false;
       }
       //验证验证码
       String code =(String) session.getAttribute(captchaProperties.getSession().getKey());
       Date date =(Date)session.getAttribute(captchaProperties.getSession().getDate());
       if(captcha.equalsIgnoreCase(code)&&date!=null&&(System.currentTimeMillis()-date.getTime())<time){
           return  true;
       }
       return false;
    }
}



