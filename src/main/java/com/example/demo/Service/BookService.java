package com.example.demo.Service;

import com.example.demo.Repo.BookRepo;
import com.example.demo.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private static final List<Book> bookList = new ArrayList<>();

    public List<Book> getAllBooks() {
        return bookList;
    }

    public Book addBook(Book book) {
        bookList.add(book);
        return book;
    }

    public Book getBookById(int id) {
        return bookList.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Book> getBookByAuthor(String author) {
        return bookList.stream()
                .filter(book -> book.getAuthor().equals(author))
                .collect(Collectors.toList());
    }

    public List<Book> getBooksBelow500(Double price) {
        return bookList.stream()
                .filter(book -> book.getPrice() <= price)
                .collect(Collectors.toList());
    }

    public Book updateBook(int id, Book updatedBook) {
        for (int i = 0; i < bookList.size(); i++) {
            Book existingBook = bookList.get(i);
            if (existingBook.getId() == id) {
                existingBook.setTitle(updatedBook.getTitle());
                existingBook.setAuthor(updatedBook.getAuthor());
                existingBook.setPrice(updatedBook.getPrice());
                return existingBook;
            }
        }
        return null; // Not found
    }

    public boolean deleteBook(int id) {
        return bookList.removeIf(book -> book.getId() == id);
    }

    public int TotalBooks(){
        return bookList.size();
    }
}
