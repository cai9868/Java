package com.cbw.book.controller;

import com.cbw.book.enums.BookStatusEnum;
import com.cbw.book.model.*;
import com.cbw.book.service.BookService;
import com.cbw.book.constant.Constants;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;
//    @RequestMapping("/getList")
//    public List<BookInfo> getList(){
//        BookService bookService = new BookService();
//        return  bookService.getList();
//    }
    @RequestMapping(value = "/addBook",produces = "application/json")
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
    public Result<ResponseResult<BookInfo>> getListByPage(PageRequest pageRequest, HttpSession session){
//        if(session.getAttribute(Constants.SESSION_USER_KEY)==null){
//            return Result.unlogin();
//        }
//        UserInfo userInfo = (UserInfo)session.getAttribute(Constants.SESSION_USER_KEY);
//        if(userInfo == null ||userInfo.getId()<=0){
//            //用户未登录
//            return Result.unlogin();
//        }
        //1.参数校验
        //2.返回参数
        ResponseResult<BookInfo> listByPage = bookService.getListByPage(pageRequest);
        return Result.success(listByPage);

    }
    @RequestMapping("/queryBookById")
    public BookInfo queryBookById(Integer bookId){
        log.info("查询的信息,bookId"+bookId);
        return bookService.queryBookById(bookId);
    }
    @RequestMapping( "/updateBook")
    public Result updateBook(BookInfo bookInfo){
        log.info("修改图书,bookInfo: {}",bookInfo);
        try{
            bookService.updateBook(bookInfo);
            return Result.success("");
        }catch (Exception a){
            log.error("修改图书出错,a: ",a);
            return Result.fail("修改图书异常");
        }
    }
    @RequestMapping(value = "/deleteBook",produces = "application/json")
    public String deleteBook(Integer bookId){
        log.info("删除图书,bookId: {}",bookId);
        try{
            BookInfo bookInfo = new BookInfo();
            bookInfo.setId(bookId);
            bookInfo.setStatus(BookStatusEnum.DELETED.getCode());
            bookService.updateBook(bookInfo);
            return "";
        }catch (Exception a){
            log.error("删除图书出错,a: ",a);
            return "删除图书异常";
        }
    }
    @RequestMapping("/bathDelete")
    public Boolean batchDelete(@RequestParam List<Integer> ids){
        log.info("删除图书,bookIds: {}",ids);
        try{
            bookService.bathDelete(ids);
            return true;
        } catch (Exception e) {
           log.error("批量删除图书失败,e: ",e);
           return false;
        }

    }



}
