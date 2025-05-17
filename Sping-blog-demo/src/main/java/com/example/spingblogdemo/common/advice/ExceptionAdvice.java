package com.example.spingblogdemo.common.advice;

import com.example.spingblogdemo.common.exception.BlogException;
import com.example.spingblogdemo.pojo.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
@Slf4j
@ResponseBody
@ControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler()
    public Result exceptionHandler(Exception exception) {
        log.error("发生异常,exception:",exception);
        return Result.fail(exception.getMessage());
    }
    @ExceptionHandler()
    public Result exceptionHandler(BlogException exception) {
        log.error("发生异常,exception:",exception);
        return Result.fail(exception.getMessage());
    }

}
