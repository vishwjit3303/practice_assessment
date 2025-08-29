package com.library.management.dto;

import lombok.Data;

@Data
public class BookResponseDTO {
    private Long bookId;
    private String title;
    private String author;
    private String isbn;
    private int publishedYear;
    private int availableCopies;
    private int totalCopies;
}