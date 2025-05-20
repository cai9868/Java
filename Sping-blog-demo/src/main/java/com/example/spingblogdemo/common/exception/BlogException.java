package com.example.spingblogdemo.common.exception;

import lombok.Data;

@Data
public class BlogException extends RuntimeException {
    private int code;
    private String msg;

    public BlogException(String msg) {
        this.code = code;
        this.msg = msg;
    }
}
