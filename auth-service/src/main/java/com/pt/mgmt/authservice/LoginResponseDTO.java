package com.pt.mgmt.authservice;

import lombok.Data;

@Data
public class LoginResponseDTO {

    private final String token;

    public  LoginResponseDTO(String token) {
        this.token = token;
    }
}
