package kh.edu.istad.restapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){
//        Map<String, Object> body = new HashMap<>();
//        body.put("message", e.getReason());
//        body.put("status", e.getStatusCode().value());
//        body.put("timestamp", LocalDateTime.now());
//
//
        RestErrorResponse<?> response = RestErrorResponse.builder()
//                .message(e.getReason())
                .message("Business logic error, please check")
                .status(e.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .details(e.getReason())
                .build();
        return ResponseEntity.status(e.getStatusCode())
                .body(response);
    }
}
