package com.library.management.service;

import com.library.management.dto.BookRequestDTO;
import com.library.management.dto.BookResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {
    BookResponseDTO addBook(BookRequestDTO bookDTO);
    Page<BookResponseDTO> getAllBooks(Pageable pageable);
    BookResponseDTO getBookById(Long id);
    BookResponseDTO updateBook(Long id, BookRequestDTO bookDTO);
    List<BookResponseDTO> searchBooks(String keyword);
    void borrowBook(Long bookId, Long memberId);
    void returnBook(Long bookId, Long memberId);
    List<BookResponseDTO> getAvailableBooks();
}