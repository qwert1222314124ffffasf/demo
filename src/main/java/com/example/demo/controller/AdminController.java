package com.example.demo.controller;

import com.example.demo.entity.Book;
import com.example.demo.entity.BorrowRecord;
import com.example.demo.entity.Reader;
import com.example.demo.service.BookService;
import com.example.demo.service.BorrowRecordService;
import com.example.demo.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookService bookService;

    @Autowired
    private ReaderService readerService;

    @Autowired
    private BorrowRecordService borrowRecordService;

    /**
     * 图书列表页面
     */
    @GetMapping({"", "/", "/book/list"})
    public String bookList(@RequestParam(required = false) String bookName,
                           @RequestParam(required = false) String author,
                           Model model) {
        model.addAttribute("bookList", bookService.findByCondition(bookName, author));
        model.addAttribute("bookName", bookName);
        model.addAttribute("author", author);
        return "admin-index";
    }

    /**
     * 删除图书
     */
    @GetMapping("/book/delete")
    public String deleteBook(@RequestParam Long id) {
        bookService.deleteById(id);
        return "redirect:/admin/book/list";
    }

    /**
     * 新增图书页面
     */
    @GetMapping("/book/add")
    public String addBookPage() {
        return "book-add";
    }

    /**
     * 保存新增图书
     */
    @PostMapping("/book/add")
    public String addBook(Book book) {
        bookService.save(book);
        return "redirect:/admin/book/list";
    }

    /**
     * 修改图书页面
     */
    @GetMapping("/book/edit")
    public String editBookPage(@RequestParam Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "book-edit";
    }

    /**
     * 保存修改图书
     */
    @PostMapping("/book/edit")
    public String editBook(Book book) {
        bookService.update(book);
        return "redirect:/admin/book/list";
    }

    /**
     * 读者列表页面
     */
    @GetMapping("/reader/list")
    public String readerList(Model model) {
        model.addAttribute("readerList", readerService.findAll());
        return "admin-reader-list";
    }

    /**
     * 新增读者页面
     */
    @GetMapping("/reader/add")
    public String addReaderPage() {
        return "admin-reader-add";
    }

    /**
     * 保存新增读者
     */
    @PostMapping("/reader/add")
    public String addReader(Reader reader) {
        readerService.register(reader.getReaderId(), reader.getPassword(), reader.getName());
        return "redirect:/admin/reader/list";
    }

    /**
     * 修改读者页面
     */
    @GetMapping("/reader/edit")
    public String editReaderPage(@RequestParam Long id, Model model) {
        Reader reader = readerService.findById(id);
        model.addAttribute("reader", reader);
        return "admin-reader-edit";
    }

    /**
     * 保存修改读者
     */
    @PostMapping("/reader/edit")
    public String editReader(Reader reader) {
        readerService.update(reader);
        return "redirect:/admin/reader/list";
    }

    /**
     * 删除读者
     */
    @GetMapping("/reader/delete")
    public String deleteReader(@RequestParam Long id) {
        readerService.deleteById(id);
        return "redirect:/admin/reader/list";
    }

    /**
     * 借阅记录页面
     */
    @GetMapping("/borrow/list")
    public String borrowList(Model model) {
        model.addAttribute("borrowRecords", borrowRecordService.findAll());
        return "admin-borrow-list";
    }

    /**
     * 归还图书
     */
    @PostMapping("/borrow/return")
    public String returnBook(@RequestParam Long recordId) {
        // 更新借阅记录为已归还状态
        borrowRecordService.updateReturnStatus(recordId, 1);
        
        // 获取借阅记录以获取图书编号
        BorrowRecord borrowRecord = borrowRecordService.findById(recordId);
        if (borrowRecord != null) {
            // 增加对应图书的库存
            bookService.increaseStockByBookNo(borrowRecord.getBookNo());
        }
        
        return "redirect:/admin/borrow/list";
    }
}
