package com.example.demo.mapper;

import com.example.demo.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BookMapper {

    /**
     * 查询所有图书
     */
    List<Book> findAll();

    /**
     * 根据条件查询图书
     */
    List<Book> findByCondition(@Param("bookName") String bookName, @Param("author") String author);

    /**
     * 根据ID查询图书
     */
    Book findById(@Param("id") Long id);

    /**
     * 新增图书
     */
    int insert(Book book);

    /**
     * 更新图书
     */
    int update(Book book);

    /**
     * 删除图书
     */
    int deleteById(@Param("id") Long id);

    /**
     * 减少图书库存
     */
    int reduceStock(@Param("id") Long id);

    /**
     * 增加图书库存
     */
    int increaseStockByBookNo(@Param("bookNo") String bookNo);
}
