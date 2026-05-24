package com.example.demo.controller;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import com.example.demo.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/reader")
public class ReaderController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BorrowRecordService borrowRecordService;

    /**
     * 读者端图书查询页面
     */
    @GetMapping({"", "/", "/book/list"})
    public String bookList(@RequestParam(required = false) String bookName,
                           @RequestParam(required = false) String author,
                           Model model) {
        model.addAttribute("bookList", bookService.findByCondition(bookName, author));
        model.addAttribute("bookName", bookName);
        model.addAttribute("author", author);
        return "reader-index";
    }

    /**
     * 读者端我的借阅页面
     */
    @GetMapping("/borrow/my")
    public String myBorrow(Model model, HttpSession session) {
        // 获取当前登录的读者信息（从session中获取）
        String readerId = (String) session.getAttribute("readerId");
        String readerName = (String) session.getAttribute("readerName");
        
        // 检查读者是否已登录
        if (readerId == null || readerName == null) {
            model.addAttribute("error", "请先登录");
            return "redirect:/login";
        }
        
        // 查询当前读者的借阅记录
        model.addAttribute("borrowRecords", borrowRecordService.findByReaderId(readerId));
        model.addAttribute("readerName", readerName);
        
        return "my-borrow";
    }

    /**
     * 借阅图书
     */
    @PostMapping("/borrow/add")
    public String borrowBook(@RequestParam Long bookId, Model model, jakarta.servlet.http.HttpSession session) {
        // 获取当前登录的读者信息（从session中获取）
        String readerId = (String) session.getAttribute("readerId");
        String readerName = (String) session.getAttribute("readerName");
        
        // 检查读者是否已登录
        if (readerId == null || readerName == null) {
            model.addAttribute("error", "请先登录");
            return "redirect:/login";
        }
        
        // 获取图书信息
        Book book = bookService.findById(bookId);
        if (book != null && book.getStock() > 0) {
            // 减少图书库存
            bookService.reduceStock(bookId);
            
            // 添加借阅记录
            borrowRecordService.addBorrowRecord(readerId, readerName, book.getBookNo(), book.getName());
            
            return "redirect:/reader/book/list";
        } else {
            model.addAttribute("error", "图书库存不足");
            return "reader-index";
        }
    }
}
