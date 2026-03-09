package com.example;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex){

        ErrorResponse error =
                new ErrorResponse(LocalDateTime.now(),ex.getMessage(),404);

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException ex){

        ErrorResponse error =
                new ErrorResponse(LocalDateTime.now(),ex.getMessage(),400);

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }

}
