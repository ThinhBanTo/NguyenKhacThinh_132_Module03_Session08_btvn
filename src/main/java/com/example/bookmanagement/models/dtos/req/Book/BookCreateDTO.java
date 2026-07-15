package com.example.bookmanagement.models.dtos.req.Book;

import com.example.bookmanagement.utils.annotations.FileExtension;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookCreateDTO {
    private String title;
    private String author;
    private Integer stock;
    @FileExtension(allowedExtensions = {".jpg",".jpeg",".png"}, message = "Image Formated Failed")
    private MultipartFile coverImage;
}
