package com.example.bookmanagement.controllers;

import com.example.bookmanagement.models.dtos.req.Borrow.BorrowCreateDTO;
import com.example.bookmanagement.models.dtos.res.ApiResponse;
import com.example.bookmanagement.models.entities.Borrow;
import com.example.bookmanagement.models.services.IBorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/borrows")
public class BorrowController {
    private final IBorrowService borrowService;
    @PostMapping
    public ResponseEntity<?> addBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        return ResponseEntity.status(201).body(
            ApiResponse .builder()
                        .status("201")
                        .message("Created Borrow Successfully")
                        .data(borrowService.addBorrow(dto))
                        .build()
        );
    }
    @PatchMapping("/{id}/return")
    public ResponseEntity<?> updateBorrow(@PathVariable Long id) {
        return ResponseEntity.status(200).body(
                ApiResponse .builder()
                        .status("200")
                        .message("Returned BorrowTicket Successfully")
                        .data(borrowService.returnBook(id))
                        .build()
        );
    }
}
