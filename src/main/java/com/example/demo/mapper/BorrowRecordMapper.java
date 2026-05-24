package com.example.demo.mapper;

import com.example.demo.entity.BorrowRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BorrowRecordMapper {

    /**
     * 添加借阅记录
     */
    @Insert("INSERT INTO borrow_record (reader_id, reader_name, book_no, book_name, is_returned, borrow_date) " +
            "VALUES (#{readerId}, #{readerName}, #{bookNo}, #{bookName}, #{isReturned}, #{borrowDate})")
    void insertBorrowRecord(BorrowRecord borrowRecord);

    /**
     * 根据读者ID查询借阅记录
     */
    @Select("SELECT * FROM borrow_record WHERE reader_id = #{readerId} ORDER BY borrow_date DESC")
    List<BorrowRecord> findByReaderId(@Param("readerId") String readerId);

    /**
     * 查询所有借阅记录
     */
    @Select("SELECT * FROM borrow_record ORDER BY borrow_date DESC")
    List<BorrowRecord> findAll();

    /**
     * 根据ID查询借阅记录
     */
    @Select("SELECT * FROM borrow_record WHERE id = #{id}")
    BorrowRecord findById(@Param("id") Long id);

    /**
     * 更新归还状态
     */
    @org.apache.ibatis.annotations.Update("UPDATE borrow_record SET is_returned = #{isReturned} WHERE id = #{id}")
    void updateReturnStatus(@Param("id") Long id, @Param("isReturned") Integer isReturned);
}