package com.booklist.dto;

import com.booklist.entity.BookStatus;
import jakarta.validation.constraints.*;

public class BookDto {

    @NotBlank(message = "Judul tidak boleh kosong")
    private String title;

    @NotBlank(message = "Penulis tidak boleh kosong")
    private String author;

    private String genre;

    private String description;

    private String coverUrl;

    @NotNull(message = "Status tidak boleh kosong")
    private BookStatus status;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }
}
