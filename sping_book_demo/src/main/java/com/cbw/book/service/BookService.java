package com.cbw.book.service;

import com.cbw.book.Mapper.BookMapper;
import com.cbw.book.dao.BookDao;
import com.cbw.book.enums.BookStatusEnum;
import com.cbw.book.model.BookInfo;
import com.cbw.book.model.PageRequest;
import com.cbw.book.model.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
@Service
public class BookService {
    @Autowired
    private BookMapper bookMapper;
//        @RequestMapping("/getList")
//        public List<BookInfo> getList() {
//            BookDao bookDao = new BookDao();
//            List<BookInfo> bookInfos = bookDao.Data();
//            for (BookInfo bookInfo : bookInfos) {
//                if (bookInfo.getStatus() == 1) {
//                    bookInfo.setStatusCN("可借阅");
//                } else {
//                    bookInfo.setStatusCN("不可借阅");
//                }
//            }
//            return bookInfos;
//        }

    public void addBook(BookInfo bookInfo) {
            bookMapper.addBook(bookInfo);
    }
    public ResponseResult<BookInfo> getListByPage(PageRequest pageRequest){
            Integer count = bookMapper.count();

            List<BookInfo> bookInfos = bookMapper.selectBooksByPage(pageRequest);
            //对得到的数据库中的值进行二次封装
            //下面是状态值，使用枚举类
//            for (BookInfo bookInfo : bookInfos) {
//                if (bookInfo.getStatus() == 1) {
//                    bookInfo.setStatusCN("可借阅");
//                } else {
//                    bookInfo.setStatusCN("不可借阅");
//                }
//            }
                for (BookInfo bookInfo : bookInfos){
                    bookInfo.setStatusCN(BookStatusEnum.getStatusByCode(bookInfo.getStatus()).getDesc());
                }

            return new ResponseResult<>(count,bookInfos,pageRequest);


    }

    public BookInfo queryBookById(Integer bookId) {
            return bookMapper.queryBookById(bookId);
    }

    public void updateBook(BookInfo bookInfo) {
            bookMapper.updateBook(bookInfo);
    }

    public Integer bathDelete(List<Integer> ids){
           return  bookMapper.bathDelete(ids);
    }
}
