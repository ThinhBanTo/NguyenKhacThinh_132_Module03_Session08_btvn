package com.example.bookmanagement.models.services.impl;

import com.example.bookmanagement.models.dtos.req.Reader.ReaderCreateDTO;
import com.example.bookmanagement.models.entities.Reader;
import com.example.bookmanagement.models.repo.IReaderRepo;
import com.example.bookmanagement.models.services.IReaderService;
import com.example.bookmanagement.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReaderServiceImpl implements IReaderService {
    private final IReaderRepo readerRepo;
    private final UploadService  uploadService;

    @Override
    public Reader createReader(ReaderCreateDTO dto) {
        if (readerRepo.existsByEmail(dto.getEmail())) throw new RuntimeException("Email Already Exists");
        Reader reader = Reader.builder()
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .phoneNumber(dto.getPhoneNumber())
                .address(dto.getAddress())
                .avatarUrl(uploadService.uploadFileToCloudinary(dto.getAvatarFile()))
                .build();
        return readerRepo.save(reader);
    }
}
