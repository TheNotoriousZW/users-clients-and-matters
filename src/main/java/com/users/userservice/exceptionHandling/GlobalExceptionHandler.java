package com.users.userservice.exceptionHandling;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ExceptionDetail> handleUserNotFound(UserNotFoundException userNotFound){
        ExceptionDetail ed = ExceptionDetail.builder()
                                            .title("User not found")
                                            .description(userNotFound.getMessage())
                                            .status("404")
                                            .code(userNotFound.getCode())
                                            .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ed);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ExceptionDetail> handleBadCreation(MethodArgumentNotValidException methodException){
        ExceptionDetail ed = ExceptionDetail.builder()
                                            .title("Invalid creation inputs")
                                            .description(methodException.getMessage())
                                            .status("400")
                                            .code("INVALID FIELDS")
                                            .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ed);
    }

}
