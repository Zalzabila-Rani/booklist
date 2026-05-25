package com.booklist.service;

import com.booklist.dto.BookDto;
import com.booklist.entity.Book;
import com.booklist.entity.BookStatus;
import com.booklist.entity.User;
import com.booklist.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAllByUser(User user) {
        return bookRepository.findByUser(user);
    }

    @Override
    public List<Book> findByUserAndStatus(User user, BookStatus status) {
        return bookRepository.findByUserAndStatus(user, status);
    }

    @Override
    public Book findByIdAndUser(Long id, User user) {
        return bookRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan atau bukan milik Anda"));
    }

    @Override
    @Transactional
    public Book save(BookDto dto, User user) {
        Book book = new Book(
                dto.getTitle(),
                dto.getAuthor(),
                dto.getGenre(),
                dto.getDescription(),
                dto.getCoverUrl(),
                dto.getStatus(),
                user
        );
        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public Book update(Long id, BookDto dto, User user) {
        Book book = findByIdAndUser(id, user);
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setDescription(dto.getDescription());
        book.setCoverUrl(dto.getCoverUrl());
        book.setStatus(dto.getStatus());
        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public void delete(Long id, User user) {
        Book book = findByIdAndUser(id, user);
        bookRepository.delete(book);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, BookStatus status, User user) {
        Book book = findByIdAndUser(id, user);
        book.setStatus(status);
        bookRepository.save(book);
    }
}
