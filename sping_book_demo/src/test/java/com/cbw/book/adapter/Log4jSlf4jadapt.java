package com.cbw.book.adapter;

public class Log4jSlf4jadapt implements SLf4jApi{
    private Log4j log4j;
    public Log4jSlf4jadapt(Log4j log4j) {
        this.log4j = log4j;
    }
    public void log(String log) {
        log4j.log(log);

    }
}
