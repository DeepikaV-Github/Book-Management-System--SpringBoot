package com.example.demo.Repo;

import com.example.demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class BookRepo implements JpaRepository<Book,Integer> {
}
