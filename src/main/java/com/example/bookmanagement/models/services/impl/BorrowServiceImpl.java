package com.example.bookmanagement.models.services.impl;

import com.example.bookmanagement.exceptions.BookAlreadyReturnedException;
import com.example.bookmanagement.exceptions.ResourceNotFoundException;
import com.example.bookmanagement.models.dtos.req.Borrow.BorrowCreateDTO;
import com.example.bookmanagement.models.entities.Book;
import com.example.bookmanagement.models.entities.Borrow;
import com.example.bookmanagement.models.entities.Status;
import com.example.bookmanagement.models.repo.IBookRepo;
import com.example.bookmanagement.models.repo.IBorrowRepo;
import com.example.bookmanagement.models.services.IBorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RequiredArgsConstructor
@Service
public class BorrowServiceImpl implements IBorrowService {
    private final IBorrowRepo borrowRepo;
    private final IBookRepo bookRepo;

    @Override
    public Borrow addBorrow(BorrowCreateDTO dto) {
        Borrow borrow = Borrow.builder()
                .username(dto.getUsername())
                .bookId(dto.getBookId())
                .status(Status.BORROWING)
                .build();
       return borrowRepo.save(borrow);
    }

    @Override
    public Borrow returnBook(Long ticketId) {
        Borrow borrow = borrowRepo.findById(ticketId).orElseThrow(()-> new ResourceNotFoundException("BorrowTicket id "+ticketId+" Not Found"));
        if (Status.RETURNED.equals(borrow.getStatus())) throw new BookAlreadyReturnedException("BorrowTicket id "+ticketId+" is already returned");
        borrow.setStatus(Status.RETURNED);
        borrow.setReturnDate(LocalDate.now());
        Book book = bookRepo.findById(borrow.getBookId()).orElseThrow(()->  new ResourceNotFoundException("Book id "+borrow.getBookId()+" Not Found"));
        book.setStock(book.getStock()+1);
        return borrowRepo.save(borrow);
    }
}
