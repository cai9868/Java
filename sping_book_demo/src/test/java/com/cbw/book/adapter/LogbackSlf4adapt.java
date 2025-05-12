package com.cbw.book.adapter;

import lombok.extern.slf4j.Slf4j;

public class LogbackSlf4adapt implements SLf4jApi {
    private Logback logback;
    public LogbackSlf4adapt(Logback logback) {
        this.logback = logback;
    }
    public void log(String log) {
        logback.logback(log);

    }
}
