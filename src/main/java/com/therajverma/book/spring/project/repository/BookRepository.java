package com.therajverma.book.spring.project.repository;
import com.therajverma.book.spring.project.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {

}