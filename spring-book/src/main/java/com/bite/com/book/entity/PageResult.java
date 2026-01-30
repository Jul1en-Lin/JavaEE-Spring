package com.bite.com.book.entity;

import lombok.Data;

import java.util.List;

/*
  返回分页数据结构。
 */
@Data
public class PageResult<T extends BookInfo> {
    private Integer count; // 返回总页数
    private List<BookInfo> result; // 表示当前页的记录列表

    public PageResult(Integer count, List<BookInfo> result) {
        this.count = count;
        this.result = result;
    }
}
