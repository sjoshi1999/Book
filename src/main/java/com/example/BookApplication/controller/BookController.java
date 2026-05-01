package com.example.BookApplication.controller;

import com.example.BookApplication.entity.Book;
import com.example.BookApplication.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;

@RestController
@RequestMapping("/book/v1/")
public class BookController {
    @Autowired
    BookService service;

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book savedBook = service.addBook(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/Book/{bookName}")
    public  ResponseEntity<Book> getBookNyName(@PathVariable("bookName") String name){
        Book bookByName = service.getBookByname(name);
        return ResponseEntity.ok(bookByName);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
        Book updateBook = service.updateBook(book);
        return ResponseEntity.ok(updateBook);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable("id") Integer id){
         service.deleteBook(id);
        return  ResponseEntity.ok().build();
    }
}
