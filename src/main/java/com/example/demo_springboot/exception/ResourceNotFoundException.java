package com.example.demo_springboot.exception;

// Ngoại lệ tùy chỉnh khi không tìm thấy tài nguyên (Resource)
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
