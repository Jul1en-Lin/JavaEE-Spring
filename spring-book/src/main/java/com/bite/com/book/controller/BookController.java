package com.bite.com.book.controller;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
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

    /**
     * mock 数据
     * @return 图书列表*/
    /*public List<BookInfo> getList_mock() {
        List<BookInfo> bookInfos = null;
        // 此处先mock测试一下数据
        bookInfos = mock();
        return bookInfos;
    }
    private List<BookInfo> mock() {
        List<BookInfo> list = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            BookInfo bookInfo = new BookInfo();
            bookInfo.setPrice(BigDecimal.valueOf(new Random().nextInt(100)));
            bookInfo.setId(i);
            bookInfo.setCount(new Random().nextInt(10));
            bookInfo.setBookName("图书：" + i);
            bookInfo.setAuthor("作者：" + i);
            bookInfo.setPublish("出版社：" + i);
            bookInfo.setStatus(i % 5 == 0 ? 1 : 2);// 1-可借阅 2-不可借阅
            list.add(bookInfo);
        }
        return list;
    }*/

    @RequestMapping("/getList")
    public List<BookInfo> getList() {
        return bookService.getList();
    }

    @RequestMapping("/addBook")
    public String addBook(BookInfo bookInfo) {
        if (bookInfo == null) {
            log.error("bookInfo 对象为空");
            return "添加失败";
        }
        boolean result = bookService.addBook(bookInfo);
        return result ? "添加成功" : "添加失败";
    }
}
