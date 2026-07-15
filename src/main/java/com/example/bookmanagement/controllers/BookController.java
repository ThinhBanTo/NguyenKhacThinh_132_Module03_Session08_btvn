package com.example.bookmanagement.controllers;

import com.example.bookmanagement.models.dtos.req.Book.BookCreateDTO;
import com.example.bookmanagement.models.dtos.req.Book.BookUpdateStockDTO;
import com.example.bookmanagement.models.dtos.res.ApiResponse;
import com.example.bookmanagement.models.dtos.res.ErrorResponse;
import com.example.bookmanagement.models.services.IBookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/books")
public class BookController {
    private final IBookService bookService;
    @PostMapping
    public ResponseEntity<?> createBook(@Valid @ModelAttribute BookCreateDTO dto) {
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .status("200")
                        .message("Created Book Sucessfully")
                        .data(bookService.createBook(dto))
                        .build()
        );
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @Valid @RequestBody BookUpdateStockDTO dto) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("201")
                        .message("Update Stock Successfully")
                        .data(bookService.updateBook(id, dto))
                        .build()
        );
    }
}
