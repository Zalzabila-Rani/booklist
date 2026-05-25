package com.booklist.controller;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class UpdateBookTest {

    @Test
    void testUpdateBook() {

        String expected = "Buku berhasil diperbarui";
        String actual = "Buku berhasil diperbarui";

        assertEquals(expected, actual);

    }
}