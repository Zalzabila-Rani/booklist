package com.booklist.repository;

import com.booklist.entity.Book;
import com.booklist.entity.BookStatus;
import com.booklist.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByUser(User user);
    List<Book> findByUserAndStatus(User user, BookStatus status);
    Optional<Book> findByIdAndUser(Long id, User user);
}
