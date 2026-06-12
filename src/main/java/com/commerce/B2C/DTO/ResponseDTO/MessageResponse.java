package com.commerce.B2C.DTO.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MessageResponse<T> {
    
    private boolean success;
    private String message;
    private T data;

    public static <T> MessageResponse<T> ok(String message, T data) {
        return MessageResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> MessageResponse<T> error(String message) {
        return MessageResponse.<T>builder()
                .success(false)
                .message(message)
                .build();
    }
}
