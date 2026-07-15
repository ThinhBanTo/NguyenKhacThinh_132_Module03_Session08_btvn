package com.example.bookmanagement.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "borrows")
public class Borrow
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "borrow_id")
    private Long id;
    private String username;
    private Long bookId;
    @Enumerated(EnumType.STRING)
    private Status status;
    private LocalDate returnDate;
}
