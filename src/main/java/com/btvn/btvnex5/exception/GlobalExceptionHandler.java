package com.btvn.btvnex5.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    // Bắt lỗi khi vi phạm luật Thần đèn (Hết lượt, ước sai cấu trúc nghiệp vụ)
    @ExceptionHandler(GenieException.class)
    public ResponseEntity<Map<String, String>> handleGenieException(GenieException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("status", "Forbidden");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    // Bắt lỗi khi Client gửi dữ liệu thiếu hoặc sai định dạng đầu vào
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("status", "Bad Request");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
