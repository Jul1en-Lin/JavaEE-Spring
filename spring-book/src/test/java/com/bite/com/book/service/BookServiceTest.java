package com.bite.com.book.service;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.mapper.BookMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookServiceTest {

    @Autowired
    private BookMapper bookMapper;
    @Test
    void queryBookById() {
        System.out.println(bookMapper.queryBookById(5));
    }
    @Test
    void updateBook() {
        BookInfo book = new BookInfo();
        book.setId(1);
        System.out.println(bookMapper.updateBookById(book));
    }
}