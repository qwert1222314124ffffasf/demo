package com.example.demo.mapper;

import com.example.demo.entity.Reader;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ReaderMapper {

    /**
     * 根据读者账号和密码查询
     */
    Reader findByReaderIdAndPassword(@Param("readerId") String readerId, @Param("password") String password);

    /**
     * 根据读者账号查询
     */
    Reader findByReaderId(@Param("readerId") String readerId);

    /**
     * 新增读者
     */
    int insert(Reader reader);

    /**
     * 查询所有读者
     */
    java.util.List<Reader> findAll();

    /**
     * 根据ID查询读者
     */
    Reader findById(@Param("id") Long id);

    /**
     * 更新读者
     */
    int update(Reader reader);

    /**
     * 删除读者
     */
    int deleteById(@Param("id") Long id);
}
