package com.library.management.dto;

import lombok.Data;

@Data
public class ErrorResponseDTO {
    private String message;
    private int status;
    private long timestamp;
}