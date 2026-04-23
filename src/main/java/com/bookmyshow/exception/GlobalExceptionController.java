package com.bookmyshow.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionController {

    @ExceptionHandler(value = TheatreNotFoundException.class)
    ResponseEntity<String> handleTheatreNotFound(TheatreNotFoundException ex){

        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(value = ScreenNotFoundException.class)
    ResponseEntity<String> handleScreenNotFound(ScreenNotFoundException ex){

        return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(value = SeatNotFoundException.class)
    ResponseEntity<String> handleScreenNotFound(SeatNotFoundException ex){

        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(value = TicketNotFoundException.class)
    ResponseEntity<String> handleScreenNotFound(TicketNotFoundException ex){

        return ResponseEntity.status(404).body(ex.getMessage());
    }
}
