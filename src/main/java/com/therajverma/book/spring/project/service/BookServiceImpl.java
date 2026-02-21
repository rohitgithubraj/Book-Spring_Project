package com.therajverma.book.spring.project.service;

import com.therajverma.book.spring.project.entity.Book;
import com.therajverma.book.spring.project.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService{

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(int id) {
        return bookRepository.findById(id).get();
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(int id, Book book) {
        Book savedBook = bookRepository.findById(id).get();
        savedBook.setTitle(book.getTitle());
        savedBook.setAuthor(book.getAuthor());
        savedBook.setPrice(book.getPrice());
        return bookRepository.save(savedBook);
    }

    @Override
    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }
}

