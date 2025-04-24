package com.sping.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/resp")
@Controller
public class RespController {
    @RequestMapping("r1")
    public String returnPage(){
        return "/index.html";
    }
}
