package com.daniel.auth_service.service.model;


import com.daniel.auth_service.model.Token;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class LoginResponse {

    private final String token;

}
