package com.example.bookmanagement.models.services.impl;

import com.example.bookmanagement.exceptions.ResourceNotFoundException;
import com.example.bookmanagement.models.dtos.req.Book.BookCreateDTO;
import com.example.bookmanagement.models.dtos.req.Book.BookUpdateStockDTO;
import com.example.bookmanagement.models.entities.Book;
import com.example.bookmanagement.models.repo.IBookRepo;
import com.example.bookmanagement.models.services.IBookService;
import com.example.bookmanagement.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class BookServiceImpl implements IBookService {
    private final IBookRepo  bookRepo;
    private final UploadService uploadService;

    @Override
    public Book createBook(BookCreateDTO dto) {
        Book book = Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .stock(dto.getStock())
                .coverUrl(uploadService.uploadFileToServer(dto.getCoverImage()))
                .build();
        return bookRepo.save(book);
    }

    @Override
    public Book updateBook(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Book with id "+id+" not found"));
        book.setStock(dto.getStock());
        return bookRepo.save(book);
    }
}
