package com.example.demo.exception;

import com.example.demo.dto.CommonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<CommonResponse> handleDataNotFoundException(DataNotFoundException ex){
        CommonResponse commonResponse = new CommonResponse(true, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(commonResponse);
    }

}
