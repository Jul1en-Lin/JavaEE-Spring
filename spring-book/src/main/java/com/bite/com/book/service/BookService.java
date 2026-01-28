package com.bite.com.book.service;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.mapper.BookMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class BookService {
    @Autowired
    private BookMapper bookMapper;
    public List<BookInfo> getList() {
        List<BookInfo> bookInfos = bookMapper.searchBook();
//        // 判断借阅情况，对statusCN解释
//        for (BookInfo bookInfo : bookInfos) {
//            if (bookInfo.getStatus() == 1) bookInfo.setStatusCN("可借阅");
//            else bookInfo.setStatusCN("不可借阅");
//        }
        return bookInfos;
    }

    public boolean addBook(BookInfo bookInfo) {
        // 检验
        if (bookInfo == null) {
            log.error("bookInfo 对象为空");
            return false;
        }
        if (!StringUtils.hasLength(bookInfo.getBookName())
            || !StringUtils.hasLength(bookInfo.getAuthor())
            || !StringUtils.hasLength(bookInfo.getPublish())
            || bookInfo.getPrice() == null
            || bookInfo.getPrice().compareTo(BigDecimal.ZERO) < 0
            || bookInfo.getCount() == null
            || bookInfo.getCount() <= 0) {
            log.error("添加图书参数不合法");
            return false;
        }

        try {
            Integer result = bookMapper.insertBook(bookInfo);
            if (result != null && result > 0) {
                log.info("图书插入成功");
                return true;
            }
        }catch (Exception e) {
            log.error("图书数据插入时失败");
        }
        return false;
    }
}
