package com.bite.com.book.entity;


import lombok.Data;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.math.BigDecimal;
import java.util.Date;

//@RestController 不处理请求 不需要用到Controller
@Data
public class BookInfo {
    private Integer id;
    private String bookName;
    private String author;
    private Integer count; // 书本数量
    private BigDecimal price; // 价格
    private String publish; // 发版日期
    private Integer status; // 借阅状态: 0-已删除 1-可借阅 2-不可借阅
    private String statusCN;
    private Date createTime;
    private Date updateTime;
}
