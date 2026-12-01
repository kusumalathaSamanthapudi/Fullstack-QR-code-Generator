package com.example.Qrgenerator.exception;

import com.google.zxing.WriterException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MissingServletRequestParameterException;

import java.io.IOException;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorResponse> HandleInvalidInput(InvalidInputException ex) {
        ErrorResponse error = new ErrorResponse(400, ex.getMessage());
        return ResponseEntity.badRequest()
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);

    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> HandleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ErrorResponse error = new ErrorResponse(400, "Invalid Value for parameter:  " + ex.getMessage());
        return ResponseEntity.badRequest()
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> HandleMissingParameter(MissingServletRequestParameterException ex) {
        ErrorResponse error = new ErrorResponse(400, "Missing parameter: " + ex.getMessage());
         return ResponseEntity.badRequest()
                 .contentType(MediaType.APPLICATION_JSON)
                 .body(error);
    }

    @ExceptionHandler(WriterException.class)
    public ResponseEntity<ErrorResponse> HandlingEncodingException ( WriterException ex){
         ErrorResponse error = new ErrorResponse(400, "Unable to encode the supplied text");
         return ResponseEntity.badRequest()
                 .contentType(MediaType.APPLICATION_JSON)
                 .body(error);

    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<ErrorResponse> HandleIoException(IOException ex){
        ErrorResponse error = new ErrorResponse(500, "Unable to create QR Code image");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);

    }





}
