package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookMapper bookMapper;

    /**
     * 查询所有图书
     */
    public List<Book> findAll() {
        return bookMapper.findAll();
    }

    /**
     * 根据条件查询图书
     */
    public List<Book> findByCondition(String bookName, String author) {
        return bookMapper.findByCondition(bookName, author);
    }

    /**
     * 根据ID查询图书
     */
    public Book findById(Long id) {
        return bookMapper.findById(id);
    }

    /**
     * 新增图书
     */
    public void save(Book book) {
        bookMapper.insert(book);
    }

    /**
     * 更新图书
     */
    public void update(Book book) {
        bookMapper.update(book);
    }

    /**
     * 删除图书
     */
    public void deleteById(Long id) {
        bookMapper.deleteById(id);
    }

    /**
     * 减少图书库存
     */
    public void reduceStock(Long bookId) {
        bookMapper.reduceStock(bookId);
    }

    /**
     * 根据图书编号增加图书库存
     */
    public void increaseStockByBookNo(String bookNo) {
        bookMapper.increaseStockByBookNo(bookNo);
    }
}
