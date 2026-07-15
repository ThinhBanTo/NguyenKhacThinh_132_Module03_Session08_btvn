package com.example.bookmanagement.controllers;

import com.example.bookmanagement.models.dtos.req.Reader.ReaderCreateDTO;
import com.example.bookmanagement.models.dtos.res.ApiResponse;
import com.example.bookmanagement.models.services.IReaderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/readers")
public class ReaderController {
    private final IReaderService  readerService;
    @PostMapping
    public ResponseEntity<?> createReader(@Valid @ModelAttribute ReaderCreateDTO dto) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("201")
                        .message("Added Reader Successfully")
                        .data(readerService.createReader(dto))
                        .build()
        );
    }
}
