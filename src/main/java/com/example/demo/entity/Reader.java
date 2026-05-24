package com.example.demo.entity;

/**
 * 读者实体类
 */
public class Reader {
    private Long id;
    private String readerId;    // 读者账号
    private String password;    // 密码
    private String name;        // 读者姓名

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
