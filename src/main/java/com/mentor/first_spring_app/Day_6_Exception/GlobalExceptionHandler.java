package com.mentor.first_spring_app.Day_6_Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex){

      Map<String, String> errors = new HashMap<>();

      for(FieldError fieldError : ex.getBindingResult().getFieldErrors()){
          errors.put(fieldError.getField(), fieldError.getDefaultMessage());

      }

      ErrorResponse response = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Bad Request", "Validation Failed", errors);
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

   }

   @ExceptionHandler(ResourceNotFoundException.class )
   public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){

      ErrorResponse response = new ErrorResponse(HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage());
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

   }

   @ExceptionHandler(IllegalArgumentException.class)
   public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex){

      ErrorResponse response = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Bad Request", ex.getMessage());
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

   }

    @ExceptionHandler(HttpMessageNotReadableException.class)
   public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException ex){

      ErrorResponse response = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Bad Request", "Malformed or Invalid json request body");
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

   }

@ExceptionHandler(Exception.class)
   public ResponseEntity<ErrorResponse> handleGeneral(Exception ex){

      ErrorResponse response = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Internal Server Error", "Something Went Wrong please try again later");
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
   }

}
