package com.example.spingblogdemo.common.advice;

import com.example.spingblogdemo.common.exception.BlogException;
import com.example.spingblogdemo.pojo.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@Slf4j
@ResponseBody
@ControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler()
    public Result exceptionHandler(BlogException exception) {
        log.error("发生异常,exception:",exception);
        return Result.fail(exception.getMsg());
    }
    @ExceptionHandler()
    public Result exceptionHandler(HandlerMethodValidationException exception) {
        log.error("发生异常,exception:",exception.getMessage());
        return Result.fail("参数校验失败");
    }

}
