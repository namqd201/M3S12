package com.tmdt.m3s12.exception;

import com.tmdt.m3s12.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception ex) {
        log.error("Lỗi hệ thống", ex);

        return ResponseEntity.status(500)
                .body(ApiResponse.builder()
                        .message("Internal Server Error")
                        .build());
    }
}