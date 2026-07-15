package com.example.bookmanagement.models.services;

import com.example.bookmanagement.models.dtos.req.Reader.ReaderCreateDTO;
import com.example.bookmanagement.models.entities.Reader;

public interface IReaderService {
    Reader createReader(ReaderCreateDTO dto);
}
