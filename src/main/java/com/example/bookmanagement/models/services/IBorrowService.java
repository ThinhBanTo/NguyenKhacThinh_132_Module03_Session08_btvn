package com.example.bookmanagement.models.services;

import com.example.bookmanagement.models.dtos.req.Borrow.BorrowCreateDTO;
import com.example.bookmanagement.models.entities.Borrow;

public interface IBorrowService {
    Borrow addBorrow(BorrowCreateDTO dto);
    Borrow returnBook(Long ticketId);
}
