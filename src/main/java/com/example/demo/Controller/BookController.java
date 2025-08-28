package com.example.demo.Controller;

import com.example.demo.Service.BookService;
import com.example.demo.entity.Book;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/search")
    public List<Book> getBooksByAuthor(@RequestParam String author) {
        return bookService.getBookByAuthor(author);
    }

    @GetMapping("/filter")
    public List<Book> booksCheaperThan(@RequestParam Double price) {
        return bookService.getBooksBelow500(price);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @PutMapping("/{id}")
    public Book updateDetailsOfBook(@PathVariable int id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String deleteBookById(@PathVariable int id) {
        if (bookService.deleteBook(id)) {
            return "Book Deleted Successfully";
        }
        return "Book Deletion Failed";
    }
}





