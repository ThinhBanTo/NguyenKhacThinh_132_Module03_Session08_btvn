package com.example.bookmanagement.models.dtos.req.Borrow;

import com.example.bookmanagement.utils.annotations.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BorrowCreateDTO {
    @NotBlank(message = "Username is blank")
    private String username;
    @ExistingBookId
    private Long bookId;
}
