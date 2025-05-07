package com.sping.demo.Controller;

import com.sping.demo.model.UserInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/resp")
@Controller
@ResponseBody
//返回页面
public class RespController {
    @RequestMapping("r1")
    public String returnPage(){
        return "/index.html";
    }

//返回数据
    @RequestMapping("r2")
    public String returnData() {
        return "我是前端需要的数据";
    }
    @RequestMapping("r3")
    public String returnHTML() {
        return "<h1>我是一级标题</h1>";
    }
    @RequestMapping(value = "r4",produces = "text/plain")
    public String returnText() {
        return "<h1>我是一级标题</h1>";
    }

    @RequestMapping(value = "/r5")
    public UserInfo returnJSON() {
        UserInfo userInfo = new UserInfo("zhangan",1,1);
        return userInfo;
    }
    @RequestMapping(value = "/r6")
    public UserInfo setStatus(HttpServletResponse response){
        response.setStatus(300);
        UserInfo userInfo = new UserInfo("zhangsan",1,1 );
        return userInfo;
    }
    @RequestMapping(value = "/r7")
    public String setHead(HttpServletResponse response){
        response.setHeader("myheader","my");
        return "设置header成功";
    }

}
