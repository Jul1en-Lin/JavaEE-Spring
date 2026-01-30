package com.bite.com.book.mapper;

import com.bite.com.book.entity.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookMapperTest {

    @Autowired
    BookMapper bookMapper;
    @Test
    void getListByPage() {
        Page testPage = new Page();
        System.out.println(bookMapper.getListByPage(testPage));
    }
}