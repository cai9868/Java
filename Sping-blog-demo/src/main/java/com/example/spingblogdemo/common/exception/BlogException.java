package com.example.spingblogdemo.common.exception;

public class BlogException extends RuntimeException {
    private int code;
    private String msg;

    public BlogException(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
