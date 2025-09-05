package com.example.shop.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;  // or email, depending on your choice
    private String password;
}
