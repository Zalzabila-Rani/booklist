package com.booklist.controller;

import com.booklist.dto.BookDto;
import com.booklist.entity.Book;
import com.booklist.entity.BookStatus;
import com.booklist.entity.User;
import com.booklist.service.BookService;
import com.booklist.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final UserService userService;

    public BookController(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
    }

    // Helper: dapatkan User dari security context
    private User getCurrentUser(UserDetails userDetails) {
        return userService.findByUsername(userDetails.getUsername());
    }

    // GET /books – Daftar semua buku
    @GetMapping
    public String listBooks(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false) String status,
            Model model) {

        User user = getCurrentUser(userDetails);
        List<Book> books;

        if (status != null && !status.isEmpty()) {
            try {
                BookStatus bookStatus = BookStatus.valueOf(status);
                books = bookService.findByUserAndStatus(user, bookStatus);
                model.addAttribute("activeStatus", status);
            } catch (IllegalArgumentException e) {
                books = bookService.findAllByUser(user);
            }
        } else {
            books = bookService.findAllByUser(user);
        }

        long wantToRead = bookService.findByUserAndStatus(user, BookStatus.WANT_TO_READ).size();
        long reading = bookService.findByUserAndStatus(user, BookStatus.READING).size();
        long completed = bookService.findByUserAndStatus(user, BookStatus.COMPLETED).size();

        model.addAttribute("books", books);
        model.addAttribute("wantToReadCount", wantToRead);
        model.addAttribute("readingCount", reading);
        model.addAttribute("completedCount", completed);
        model.addAttribute("username", user.getUsername());

        return "books/list";
    }

    // GET /books/add – Form tambah buku
    @GetMapping("/add")
    public String addBookForm(Model model) {
        model.addAttribute("bookDto", new BookDto());
        model.addAttribute("statuses", BookStatus.values());
        model.addAttribute("formAction", "/books/add");
        model.addAttribute("pageTitle", "Tambah Buku");
        return "books/form";
    }

    // POST /books/add – Simpan buku baru
    @PostMapping("/add")
    public String saveBook(
            @Valid @ModelAttribute("bookDto") BookDto dto,
            BindingResult bindingResult,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", BookStatus.values());
            model.addAttribute("formAction", "/books/add");
            model.addAttribute("pageTitle", "Tambah Buku");
            return "books/form";
        }

        User user = getCurrentUser(userDetails);
        bookService.save(dto, user);
        redirectAttributes.addFlashAttribute("successMessage", "Buku berhasil ditambahkan!");
        return "redirect:/books";
    }

    // GET /books/{id} – Detail buku
    @GetMapping("/{id}")
    public String bookDetail(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {

        User user = getCurrentUser(userDetails);
        Book book = bookService.findByIdAndUser(id, user);
        model.addAttribute("book", book);
        model.addAttribute("statuses", BookStatus.values());
        return "books/detail";
    }

    // GET /books/{id}/edit – Form edit buku
    @GetMapping("/{id}/edit")
    public String editBookForm(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {

        User user = getCurrentUser(userDetails);
        Book book = bookService.findByIdAndUser(id, user);

        BookDto dto = new BookDto();
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setGenre(book.getGenre());
        dto.setDescription(book.getDescription());
        dto.setCoverUrl(book.getCoverUrl());
        dto.setStatus(book.getStatus());

        model.addAttribute("bookDto", dto);
        model.addAttribute("bookId", id);
        model.addAttribute("statuses", BookStatus.values());
        model.addAttribute("formAction", "/books/" + id + "/edit");
        model.addAttribute("pageTitle", "Edit Buku");
        return "books/form";
    }

    // POST /books/{id}/edit – Update buku
    @PostMapping("/{id}/edit")
    public String updateBook(
            @PathVariable Long id,
            @Valid @ModelAttribute("bookDto") BookDto dto,
            BindingResult bindingResult,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", BookStatus.values());
            model.addAttribute("formAction", "/books/" + id + "/edit");
            model.addAttribute("pageTitle", "Edit Buku");
            model.addAttribute("bookId", id);
            return "books/form";
        }

        User user = getCurrentUser(userDetails);
        bookService.update(id, dto, user);
        redirectAttributes.addFlashAttribute("successMessage", "Buku berhasil diperbarui!");
        return "redirect:/books";
    }

    // POST /books/{id}/delete – Hapus buku
    @PostMapping("/{id}/delete")
    public String deleteBook(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        User user = getCurrentUser(userDetails);
        bookService.delete(id, user);
        redirectAttributes.addFlashAttribute("successMessage", "Buku berhasil dihapus!");
        return "redirect:/books";
    }

    // POST /books/{id}/status – Update status progress membaca
    @PostMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        User user = getCurrentUser(userDetails);
        BookStatus bookStatus = BookStatus.valueOf(status);
        bookService.updateStatus(id, bookStatus, user);
        redirectAttributes.addFlashAttribute("successMessage", "Status membaca berhasil diperbarui!");
        return "redirect:/books/" + id;
    }
}
