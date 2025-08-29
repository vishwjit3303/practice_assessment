package com.library.management.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookRequestDTO {
    @NotBlank(message = "Title is mandatory")
    @Size(max = 100)
    private String title;

    @NotBlank(message = "Author is mandatory")
    @Size(max = 50)
    private String author;

    @NotBlank(message = "ISBN is mandatory")
    @Pattern(regexp = "\\d{10}|\\d{13}")
    private String isbn;

    @Min(value = 1800)
    private int publishedYear;

    @Min(value = 1)
    private int totalCopies;
}