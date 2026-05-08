package com.example.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private String realName;
    private String role;
}
