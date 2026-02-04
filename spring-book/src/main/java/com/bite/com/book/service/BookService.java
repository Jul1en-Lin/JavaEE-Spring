package com.bite.com.book.service;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.entity.PageRequest;
import com.bite.com.book.entity.PageResult;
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
        // 判断借阅情况，对statusCN解释
        for (BookInfo bookInfo : bookInfos) {
            if (bookInfo.getStatus() == 1)
                bookInfo.setStatusCN("可借阅");
            else
                bookInfo.setStatusCN("不可借阅");
        }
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
        } catch (Exception e) {
            log.error("图书数据插入时失败");
        }
        return false;
    }

    public BookInfo queryBookById(Integer id) {
        BookInfo result = null;
        try {
            result = bookMapper.queryBookById(id);
        } catch (RuntimeException e) {
            log.error("id查询图书失败，e:",e);
        }
        return result;
    }

    public PageResult getListByPage(PageRequest pageRequest) {
        int count = bookMapper.count();
        List<BookInfo> bookInfos = bookMapper.getListByPage(pageRequest);
        // 处理statusCN 0-已删除 1-可借阅 2-不可借阅
        // 简洁switch，省略每一个case的break
        for(BookInfo book : bookInfos) {
            String statusCN = switch (book.getStatus()) {
                case 0 -> "已删除";
                case 1 -> "可借阅";
                case 2 -> "不可借阅";
                default -> "未知状态";
            };
            book.setStatusCN(statusCN);
        }
        return new PageResult(count,bookInfos);
    }

    /**
     * @return 更新图书数量
     */
    public int updateBook(BookInfo bookInfo) {
        Integer result = null;
        try {
            result = bookMapper.updateBookById(bookInfo);
        } catch (Exception e) {
            log.error("图书更新失败,e:", e);
        }
        return result == null ? 0 : result;
    }

    // 逻辑删除——将status设为0
    public Integer deleteBook(Integer bookId) {
        Integer result = null;
        try {
            BookInfo bookInfo = new BookInfo();
            bookInfo.setId(bookId);
            bookInfo.setStatus(0);
            // 同步数据库
            result = bookMapper.updateBookById(bookInfo);
        } catch (Exception e) {
            log.error("图书删除失败,e:", e);
        }
        return result == null ? 0 : result;
    }

    public String batchDeleteBook(List<Integer> bookIds) {
        try {
            bookMapper.batchDeleteBook(bookIds);
        } catch (RuntimeException e) {
            log.error("图书批量删除有误");
            return "图书批量删除有误";
        }
        return "";// 删除成功
    }
}
