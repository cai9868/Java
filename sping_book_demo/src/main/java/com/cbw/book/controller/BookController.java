package com.cbw.book.controller;

import com.cbw.book.model.BookInfo;
import com.cbw.book.model.PageRequest;
import com.cbw.book.model.ResponseResult;
import com.cbw.book.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Slf4j
@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;
    @RequestMapping("/getList")
    public List<BookInfo> getList(){
        BookService bookService = new BookService();
        return  bookService.getList();
    }
    @RequestMapping("/addBook")
    public String addBook(BookInfo bookInfo){
        if(!StringUtils.hasLength(bookInfo.getBookName())
                ||!StringUtils.hasLength(bookInfo.getAuthor())
                ||bookInfo.getCount()==null
                ||bookInfo.getPrice()==null
                ||!StringUtils.hasLength(bookInfo.getPublish())
                ||bookInfo.getStatus()==null){
            return "参数不合法";
        }
        try {
            bookService.addBook(bookInfo);
            return "";
        }catch (Exception e){
           return "添加图书发生异常";
        }

    }
    @RequestMapping("/getListByPage")
    public ResponseResult<BookInfo> getListByPage(PageRequest pageRequest){
        //1.参数校验
        //2.返回参数
        ResponseResult<BookInfo> listByPage = bookService.getListByPage(pageRequest);
        return  listByPage;

    }
    @RequestMapping("/queryBookById")
    public BookInfo queryBookById(Integer bookId){
        log.info("查询的信息,bookId"+bookId);
        return bookService.queryBookById(bookId);
    }
    @RequestMapping("/updateBook")
    public String updateBook(BookInfo bookInfo){
        log.info("修改图书,bookInfo: {}",bookInfo);
        try{
            bookService.updateBook(bookInfo);
            return "";
        }catch (Exception a){
            log.error("修改图书出错,a: ",a);
            return "修改图书异常";
        }
    }


}
