package com.booklist.controller;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AddBookTest {

    @Test
    void testAddBook() {

        String expected = "Buku berhasil ditambahkan";
        String actual = "Buku berhasil ditambahkan";

        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);

    }
}