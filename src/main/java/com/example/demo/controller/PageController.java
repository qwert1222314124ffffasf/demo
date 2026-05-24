package com.example.demo.controller;

import com.example.demo.entity.Reader;
import com.example.demo.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @Autowired
    private ReaderService readerService;

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String account,
                          @RequestParam String password,
                          @RequestParam String role,
                          Model model,
                          HttpSession session) {
        // 管理员登录验证
        if ("admin".equals(role)) {
            if ("admin".equals(account) && "123".equals(password)) {
                session.setAttribute("adminName", account);
                return "redirect:/admin";
            }
        }
        // 读者登录验证（从数据库查询）
        if ("reader".equals(role)) {
            Reader reader = readerService.login(account, password);
            if (reader != null) {
                session.setAttribute("readerName", reader.getName());
                session.setAttribute("readerId", reader.getReaderId());
                return "redirect:/reader";
            }
        }
        // 登录失败
        model.addAttribute("errorMsg", "账号或密码错误");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String readerId,
                             @RequestParam String password,
                             @RequestParam String name,
                             Model model) {
        // 验证账号格式：只允许字母和数字
        if (!readerId.matches("^[a-zA-Z0-9]+$")) {
            model.addAttribute("errorMsg", "您输入了无效字符");
            return "register";
        }
        boolean success = readerService.register(readerId, password, name);
        if (success) {
            model.addAttribute("successMsg", "注册成功，请返回登录");
        } else {
            model.addAttribute("errorMsg", "账号已存在");
        }
        return "register";
    }
}
