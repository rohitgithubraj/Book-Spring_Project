package com.therajverma.book.spring.project.service;
import com.therajverma.book.spring.project.entity.Book;

import java.util.List;
public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(int id);
    Book addBook(Book book);
    Book updateBook(int id, Book book);
    void deleteBook(int id);
}
