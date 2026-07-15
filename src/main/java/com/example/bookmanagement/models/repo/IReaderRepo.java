package com.example.bookmanagement.models.repo;

import com.example.bookmanagement.models.entities.Reader;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IReaderRepo extends JpaRepository<Reader,Long> {
    boolean existsByEmail(@Email(message = "Email Formatted Wrong") @NotBlank(message = "Email is blank") String email);
}
