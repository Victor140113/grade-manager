package com.api.grade_manager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handlerBeanValidation(MethodArgumentNotValidException e){

        Map<String, List<String>> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error -> {

            List<String> errorMessages = errors.computeIfAbsent(error.getField(), key -> new ArrayList<>());
            errorMessages.add(error.getDefaultMessage());

        });

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(SemesterNotFoundException.class)
    public ResponseEntity<?> handlerSemesterNotFound(SemesterNotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<?> handlerCourseNotFound(CourseNotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(GMNotFoundException.class)
    public ResponseEntity<?> handlerGMNotFound(GMNotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(GradeNotFoundException.class)
    public ResponseEntity<?> handlerGMNotFound(GradeNotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(GUNotFoundException.class)
    public ResponseEntity<?> handlerGMNotFound(GUNotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(InputIsEmptyException.class)
    public ResponseEntity<?> handlerGMNotFound(InputIsEmptyException e){

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(e.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<?> handlerGMNotFound(ConflictException e){

        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}