package com.hr.library.controller;

import org.springframework.web.bind.annotation.*;

/**
 * Implement endpoints defined in README.md
 */
@RestController
@RequestMapping("/api")
public class BookController {

    @GetMapping("/books")
    public String listBooks() {
        return "TODO list books";
    }
}
