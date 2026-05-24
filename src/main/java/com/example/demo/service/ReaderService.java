package com.example.demo.service;

import com.example.demo.entity.Reader;
import com.example.demo.mapper.ReaderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReaderService {

    @Autowired
    private ReaderMapper readerMapper;

    /**
     * 读者登录验证
     */
    public Reader login(String readerId, String password) {
        return readerMapper.findByReaderIdAndPassword(readerId, password);
    }

    /**
     * 根据账号查询读者
     */
    public Reader findByReaderId(String readerId) {
        return readerMapper.findByReaderId(readerId);
    }

    /**
     * 注册读者
     * @return true-注册成功，false-账号已存在
     */
    public boolean register(String readerId, String password, String name) {
        // 检查账号是否已存在
        if (readerMapper.findByReaderId(readerId) != null) {
            return false;
        }
        // 新增读者
        Reader reader = new Reader();
        reader.setReaderId(readerId);
        reader.setPassword(password);
        reader.setName(name);
        readerMapper.insert(reader);
        return true;
    }

    /**
     * 查询所有读者
     */
    public java.util.List<Reader> findAll() {
        return readerMapper.findAll();
    }

    /**根据ID查询读者
     */
    public Reader findById(Long id) {
        return readerMapper.findById(id);
    }

    /**
     * 更新读者
     */
    public void update(Reader reader) {
        readerMapper.update(reader);
    }

    /**
     * 删除读者
     */
    public void deleteById(Long id) {
        readerMapper.deleteById(id);
    }
}
