package com.example.bookmanagement.utils.validators;

import com.example.bookmanagement.models.repo.IBookRepo;
import com.example.bookmanagement.utils.annotations.ExistingBookId;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BookIdValidator implements ConstraintValidator<ExistingBookId,Long > {
    private final IBookRepo repo;

    @Override
    public boolean isValid(Long bookId, ConstraintValidatorContext context) {
        //để null, mặc định là true
        if (bookId == null) return true;
        return repo.existsById(bookId);
    }
}
