package com.hbykl.studentservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ProblemDetail handle(org.springframework.web.bind.MethodArgumentNotValidException ex) {

        java.util.Map<String, String> validationErrors = new java.util.HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            validationErrors.put(error.getField(), error.getDefaultMessage());
        });

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Validasyon Hatası: Lütfen gönderdiğin bilgileri kontrol et.");

        problemDetail.setTitle("Geçersiz İstek");
        problemDetail.setProperty("errors", validationErrors);

        return problemDetail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Beklenmedik bir sunucu hatası: " + ex.getMessage());
        problemDetail.setTitle("Sunucu Hatası");
        return problemDetail;
    }
}