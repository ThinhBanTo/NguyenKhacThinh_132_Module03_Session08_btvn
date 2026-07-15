package com.example.bookmanagement.utils.validators;

import com.example.bookmanagement.utils.annotations.FileExtension;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

public class FileExtensionValidator implements ConstraintValidator<FileExtension, MultipartFile> {
    String[] allowedExtensions;

    @Override
    public void initialize(FileExtension constraintAnnotation) {
        allowedExtensions = constraintAnnotation.allowedExtensions();
    }

    @Override
    public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) return false;
        String fileName = value.getOriginalFilename();
        if (fileName == null || fileName.isEmpty()) return false;
        String fileNameLower = fileName.toLowerCase();
        for (String extension : allowedExtensions) {
            if (fileNameLower.endsWith(extension)) return true;
        }
        return false;
    }
}
