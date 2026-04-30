package com.daniel.auth_service.service;


import com.daniel.auth_service.data.entity.UserEntity;
import com.daniel.auth_service.data.entity.UserRepository;
import com.daniel.auth_service.exceptions.CredentialException;
import com.daniel.auth_service.exceptions.UserNotFoundException;
import com.daniel.auth_service.model.InviteUserRequest;
import com.daniel.auth_service.service.model.LoginRequest;
import com.daniel.auth_service.service.model.LoginResponse;
import io.jsonwebtoken.*;

import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;


@Service
@Slf4j
public class AuthenticationServices {

    @Autowired
    private UserRepository userRepository;


    public LoginResponse login (LoginRequest loginRequest) throws NoSuchAlgorithmException, UserNotFoundException, CredentialException {

        UserEntity userEntity = userRepository.findByEmail(loginRequest.getEmail());

        if (userEntity == null) {
            throw new UserNotFoundException(loginRequest.getEmail());
        }

        String hashedPassword = genHashPassword(loginRequest);

        // Use constant-time comparison to prevent timing attacks
        boolean checkPassed = MessageDigest.isEqual(
                hashedPassword.getBytes(StandardCharsets.UTF_8),
                userEntity.getPassword().getBytes(StandardCharsets.UTF_8)
        );

        if (!checkPassed) {
            throw new CredentialException(loginRequest.getEmail());
        }

        return new LoginResponse(genJwtToken(loginRequest, userEntity));
    }

    public void inviteUser (InviteUserRequest inviteUserRequest) throws NoSuchAlgorithmException {

    }

    public String genHashPassword (@NonNull LoginRequest loginRequest) throws NoSuchAlgorithmException {

        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");

        byte[] hashBytes = messageDigest.digest(loginRequest.getPassword().getBytes(StandardCharsets.UTF_8));

        StringBuilder stringBuilder = new StringBuilder();

        for (byte b : hashBytes) {
            stringBuilder.append(String.format("%02x", b));
        }

        return stringBuilder.toString();
    }

    public String genJwtToken (@NonNull LoginRequest loginRequest, UserEntity userEntity) throws NoSuchAlgorithmException {

        SecretKey secretKey = Keys.hmacShaKeyFor("aB3dF6hJ9kM2nP5qS8tV1wX4yZ7cE0gI3lO6pR9uW2aD5fH8jL1nQ4sV7xY0bC3eG6iK9mP2rT5vX8z=".getBytes(StandardCharsets.UTF_8));

        JwtBuilder jwtBuilder = Jwts.builder();
        jwtBuilder.setSubject(loginRequest.getEmail());
        jwtBuilder.claim("userId", userEntity.getUid());
        jwtBuilder.setExpiration(new Date(System.currentTimeMillis() + 3600000));
        jwtBuilder.signWith(secretKey);

        log.info("JWT builder compacted with {}", jwtBuilder.compact());

        return jwtBuilder.compact();
    }

}
