package com.cbw.book.service;

import com.cbw.book.dao.BookDao;
import com.cbw.book.model.BookInfo;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

public class BookService {
        @RequestMapping("/getList")
        public List<BookInfo> getList() {
            BookDao bookDao = new BookDao();
            List<BookInfo> bookInfos = bookDao.Data();
            for (BookInfo bookInfo : bookInfos) {
                if (bookInfo.getStatus() == 1) {
                    bookInfo.setStatusCN("可借阅");
                } else {
                    bookInfo.setStatusCN("不可借阅");
                }
            }
            return bookInfos;
        }
}
