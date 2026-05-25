package com.booklist.service;

import com.booklist.dto.BookDto;
import com.booklist.entity.Book;
import com.booklist.entity.BookStatus;
import com.booklist.entity.User;

import java.util.List;

public interface BookService {
    List<Book> findAllByUser(User user);
    List<Book> findByUserAndStatus(User user, BookStatus status);
    Book findByIdAndUser(Long id, User user);
    Book save(BookDto dto, User user);
    Book update(Long id, BookDto dto, User user);
    void delete(Long id, User user);
    void updateStatus(Long id, BookStatus status, User user);
}
