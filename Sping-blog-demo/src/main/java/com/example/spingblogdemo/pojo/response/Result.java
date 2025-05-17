package com.example.spingblogdemo.pojo.response;

import com.example.spingblogdemo.enums.ResultCodeEnum;
import lombok.Data;

@Data
public class Result {
    private ResultCodeEnum  code;
    private String msg;
    private Object data;

    public static Result success( Object data) {
        Result result = new Result();
        result.setCode(ResultCodeEnum.SUCCESS);
        result.setData(data);
        return result;
    }
    public static Result fail( String msg) {
        Result result = new Result();
        result.setCode(ResultCodeEnum.FAIL);
        result.setMsg(msg);
        return result;

    }
}
