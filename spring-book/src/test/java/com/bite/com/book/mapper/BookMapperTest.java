package com.bite.com.book.mapper;

import com.bite.com.book.entity.PageRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BookMapperTest {

    @Autowired
    BookMapper bookMapper;
    @Test
    void getListByPage() {
        PageRequest testPageRequest = new PageRequest();
        System.out.println(bookMapper.getListByPage(testPageRequest));
    }
}