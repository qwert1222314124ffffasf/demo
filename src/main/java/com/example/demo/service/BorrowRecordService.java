package com.example.demo.service;

import com.example.demo.entity.BorrowRecord;
import com.example.demo.mapper.BorrowRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    /**
     * 添加借阅记录
     */
    public void addBorrowRecord(String readerId, String readerName, String bookNo, String bookName) {
        BorrowRecord borrowRecord = new BorrowRecord();
        borrowRecord.setReaderId(readerId);
        borrowRecord.setReaderName(readerName);
        borrowRecord.setBookNo(bookNo);
        borrowRecord.setBookName(bookName);
        borrowRecord.setIsReturned(0); // 默认未归还
        borrowRecord.setBorrowDate(LocalDateTime.now());

        borrowRecordMapper.insertBorrowRecord(borrowRecord);
    }

    /**
     * 根据读者ID查询借阅记录
     */
    public List<BorrowRecord> findByReaderId(String readerId) {
        return borrowRecordMapper.findByReaderId(readerId);
    }

    /**
     * 查询所有借阅记录
     */
    public List<BorrowRecord> findAll() {
        return borrowRecordMapper.findAll();
    }

    /**
     * 根据ID查询借阅记录
     */
    public BorrowRecord findById(Long id) {
        return borrowRecordMapper.findById(id);
    }

    /**
     * 更新归还状态
     */
    public void updateReturnStatus(Long id, Integer isReturned) {
        borrowRecordMapper.updateReturnStatus(id, isReturned);
    }
}