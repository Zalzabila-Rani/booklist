package com.booklist.controller;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class GetBookDetailTest {

    @Test
    void testGetBookDetail() {

        String title = "Atomic Habits";

        assertNotNull(title);

    }
}