package com.daniel.auth_service.controller;

import com.daniel.auth_service.controller.AuthenticationApi;
import com.daniel.auth_service.model.ConfirmUserRequest;
import com.daniel.auth_service.model.InviteUserRequest;
import com.daniel.auth_service.model.Token;
import com.daniel.auth_service.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController implements AuthenticationApi {

    @Override
    public ResponseEntity<Token> confirmUser(ConfirmUserRequest confirmUserRequest) {
        return null;
    }

    @Override
    public ResponseEntity<User> inviteUser(InviteUserRequest inviteUserRequest) {
        return null;
    }

    @Override
    public ResponseEntity<Token> loginUser(com.daniel.auth_service.model.LoginUserRequest loginUserRequest) {
        return null;
    }
}
