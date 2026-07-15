package com.example.bookmanagement.models.dtos.req.Reader;

import com.example.bookmanagement.utils.annotations.FileExtension;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReaderCreateDTO {
    @Email(message = "Email Formatted Wrong")
    @NotBlank(message = "Email is blank")
    private String email;

    @NotBlank(message = "fullName is blank")
    private String fullName;

    @Pattern(regexp = "(03|05|07|08|09|01[2|6|8|9])+([0-9]{8})\\b",message = "phoneNumber Formatted Wrong")
    private String phoneNumber;

    @NotBlank(message = "Address is blank")
    private String address;

    @FileExtension(allowedExtensions = {".jpeg",".jpg",".png"},message = "Only allow (jpeg|jpg|png) for ImageFile")
    private MultipartFile avatarFile;
}
