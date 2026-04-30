package com.daniel.auth_service.controller;

import com.daniel.auth_service.controller.AuthenticationApi;
import com.daniel.auth_service.mapper.AuthenticationMapper;
import com.daniel.auth_service.model.ConfirmUserRequest;
import com.daniel.auth_service.model.InviteUserRequest;
import com.daniel.auth_service.model.Token;
import com.daniel.auth_service.model.User;
import com.daniel.auth_service.service.AuthenticationServices;
import com.daniel.auth_service.service.model.LoginRequest;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController implements AuthenticationApi {

    @Autowired
    private AuthenticationServices authenticationServices;

    @Autowired
    private AuthenticationMapper authenticationMapper;

    @Override
    public ResponseEntity<Token> confirmUser(ConfirmUserRequest confirmUserRequest) {
        return null;
    }

    @Override
    public ResponseEntity<User> inviteUser(InviteUserRequest inviteUserRequest) {
        return null;
    }

    @Override
    @SneakyThrows
    public ResponseEntity<Token> loginUser(com.daniel.auth_service.model.LoginUserRequest loginUserRequest) {

        LoginRequest loginRequest = authenticationMapper.fromLoginUserRequestToLoginRequest(loginUserRequest);

        return ResponseEntity.ok(authenticationMapper.fromLoginResponseToToken(authenticationServices.login(loginRequest)));
    }
}
