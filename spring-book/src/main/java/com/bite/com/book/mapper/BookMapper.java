package com.bite.com.book.mapper;

import com.bite.com.book.entity.BookInfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface BookMapper {
    @Select("select * from book_info")
    List<BookInfo> searchBook();

    /**
     * @return 受影响的行数
     */
    @Insert("""
    insert into book_info (book_name, author, count, price, publish, status) 
    value (#{bookName}, #{author}, #{count}, #{price}, #{publish}, #{status})
    """)
    Integer insertBook(BookInfo bookInfo);
}
