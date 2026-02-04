package com.bite.com.book.mapper;

import com.bite.com.book.entity.BookInfo;
import com.bite.com.book.entity.PageRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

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

    @Select("select * from book_info where id = #{id}")
    BookInfo queryBookById(Integer id);

    @Select("select * from book_info where status != 0 limit #{offset},#{pageSize}")
    List<BookInfo> getListByPage(PageRequest pageRequest);

    @Select("select count(1) from book_info where status != 0")
    Integer count();

    // 使用动态sql，在resources/mapper/BookMapper.xml
    Integer updateBookById(BookInfo bookInfo);

    // 动态sql
    void batchDeleteBook(List<Integer> bookIds);
}
