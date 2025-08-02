package com.saisujeeth.studentattendance.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data                       // getters + setters auto
@AllArgsConstructor          // full-args constructor auto

public class ErrorResponseDto {

    private String path;            // Which URL had the problem
    private HttpStatus status;      // 404, 400, 500…
    private String message;         // “Student not found” etc.
    private LocalDateTime timestamp; // When the error happened
}
