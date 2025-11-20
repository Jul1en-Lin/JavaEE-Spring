package com.bite.com.book;


import lombok.Data;

import java.math.BigDecimal;

//@RestController 不处理请求 不需要用到Controller
@Data
public class BookInfo {
    private Integer bookId;
    private String bookName;
    private String author;
    private Integer num; // 书本数量
    // 也可以用long
    private BigDecimal price; // 价格
    private String publish; // 发版日期
    private Integer status; // 借阅状态
    private String statusCN;
}
