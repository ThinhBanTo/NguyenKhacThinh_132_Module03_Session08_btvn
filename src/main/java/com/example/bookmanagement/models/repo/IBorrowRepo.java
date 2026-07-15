package com.example.bookmanagement.models.repo;

import com.example.bookmanagement.models.entities.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IBorrowRepo extends JpaRepository<Borrow,Long> {
}
