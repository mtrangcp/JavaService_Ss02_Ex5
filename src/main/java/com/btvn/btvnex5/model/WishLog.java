package com.btvn.btvnex5.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class WishLog {
    private LocalDateTime timestamp;
    private String wishType;
    private String status;
    private String message;

    public WishLog(String wishType, String status, String message) {
        this.timestamp = LocalDateTime.now();
        this.wishType = wishType;
        this.status = status;
        this.message = message;
    }
}