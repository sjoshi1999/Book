package com.example.BookApplication.service;

import com.example.BookApplication.entity.Book;
import com.example.BookApplication.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {


    @Autowired
    BookRepository repo;
    public Book addBook(Book book) {
        return repo.save(book);
    }

    public Book getBookByname(String name) {
        return  repo.findByTitle(name);
    }

    public Book updateBook(Book book) {
        return repo.save(book);
    }

    public void deleteBook(Integer id) {
        repo.deleteById(id);
    }
}
