package com.bite.com.book.controller;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.entity.PageRequest;
import com.bite.com.book.entity.PageResult;
import com.bite.com.book.entity.Result;
import com.bite.com.book.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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

    @RequestMapping("/queryBookById")
    public BookInfo queryBookById(Integer id) {
        log.info("根据id查询图书，id:{}",id);
        if (id == null || id < 0) return null;
        return bookService.queryBookById(id);

    }

    /**
     * 后端分页功能
     * @return 图书分页数据，使用 Result 包装响应，包含 code 状态码和 data 数据
     */
    @RequestMapping("/getListByPage")
    public Result<PageResult> getListByPage(PageRequest pageRequest) {
        log.info("获取每一页信息, pageRequest: {}",pageRequest.toString());

        PageResult pageResult = bookService.getListByPage(pageRequest);
        // Result 用于统一封装响应格式，code 状态码供前端判断请求结果
        // TODO 登录验证逻辑应在拦截器或过滤器中实现，此处仅返回数据
        return Result.success(pageResult);
    }

    @RequestMapping("/updateBook")
    public String updateBook(BookInfo bookInfo) {
        log.info("更新图书");
        if (bookInfo == null) {
            log.error("图书参数有误不存在");
            return "更新失败";
        }
        int updatedBook = bookService.updateBook(bookInfo);
        return updatedBook == 0 ? "更新失败" : "更新成功";
    }

    @RequestMapping("/deleteBook")
    public String deleteBook(Integer bookId) {
        log.info("删除图书");
        if (bookId == null || bookId < 0) {
            log.error("图书参数有误不存在");
            return "删除错误";
        }
        int deleteBook = bookService.deleteBook(bookId);
        return deleteBook == 0 ? "删除失败" : "更新成功";
    }

    // 批量删除
    @RequestMapping("/batchDeleteBook")
    public String batchDeleteBook(@RequestParam List<Integer> bookIds) {
        log.info("批量删除图书,ids:{}",bookIds);
        return bookService.batchDeleteBook(bookIds);
    }
}
