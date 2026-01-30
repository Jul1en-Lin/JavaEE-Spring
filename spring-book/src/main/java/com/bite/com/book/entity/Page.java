package com.bite.com.book.entity;

import lombok.Data;

/*
 封装每一页图书的展示数据
 */
@Data
public class Page {
    private Integer currentPage = 1; // 默认为从id=1开始
    private Integer pageSize = 10; // 以10为翻页
    private Integer offset; // 起始页 默认为0

    public Integer getOffset() {
        return (currentPage - 1) * 10;
    }

    public Page(Integer currentPage) {
        this.currentPage = currentPage;
    }
    public Page() {}
}
