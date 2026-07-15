package com.example.bookmanagement.models.services;

import com.example.bookmanagement.models.dtos.req.Book.BookCreateDTO;
import com.example.bookmanagement.models.dtos.req.Book.BookUpdateStockDTO;
import com.example.bookmanagement.models.entities.Book;

public interface IBookService {
    Book createBook(BookCreateDTO createDTO);
    Book updateBook(Long id, BookUpdateStockDTO dto);
}
