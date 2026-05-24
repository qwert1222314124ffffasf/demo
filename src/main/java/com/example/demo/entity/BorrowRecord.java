package com.example.demo.entity;

import java.time.LocalDateTime;

/**
 * 借阅记录实体类
 */
public class BorrowRecord {
    private Long id;
    private String readerId;      // 读者ID
    private String readerName;    // 读者姓名
    private String bookNo;        // 图书编号
    private String bookName;      // 图书名称
    private Integer isReturned;   // 是否归还：0-未归还，1-已归还
    private LocalDateTime borrowDate; // 借阅日期

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReaderId() {
        return readerId;
    }

    public void setReaderId(String readerId) {
        this.readerId = readerId;
    }

    public String getReaderName() {
        return readerName;
    }

    public void setReaderName(String readerName) {
        this.readerName = readerName;
    }

    public String getBookNo() {
        return bookNo;
    }

    public void setBookNo(String bookNo) {
        this.bookNo = bookNo;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public Integer getIsReturned() {
        return isReturned;
    }

    public void setIsReturned(Integer isReturned) {
        this.isReturned = isReturned;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }
}