package com.daniel.auth_service.handlers;

import com.daniel.auth_service.controller.AuthenticationController;
import com.daniel.auth_service.exceptions.CredentialException;
import com.daniel.auth_service.exceptions.UserNotFoundException;
import com.daniel.auth_service.model.ErrorMessage;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.support.MetaDataAccessException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.UndeclaredThrowableException;

@RestControllerAdvice(assignableTypes = AuthenticationController.class)
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleUserNotFoundException(UserNotFoundException userNotFoundException, HttpServletRequest request) {

        log.error(userNotFoundException.getMessage(), userNotFoundException);

        return new ResponseEntity<>(new ErrorMessage().error("login failed"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(CredentialException.class)
    public ResponseEntity<ErrorMessage> handleCredentialException(CredentialException credentialException, HttpServletRequest request) {

        log.error(credentialException.getMessage(), credentialException);

        return new ResponseEntity<>(new ErrorMessage().error("Credential Failed"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage> handleMethodArgumentNotValidException(MethodArgumentNotValidException methodArgumentNotValidException) {
        log.error(methodArgumentNotValidException.getMessage(), methodArgumentNotValidException);
        return new ResponseEntity<>(new ErrorMessage().error("Validation Failed"), HttpStatus.BAD_REQUEST);
    }

    //@ExceptionHandler(UndeclaredThrowableException.class)
    public ResponseEntity<ErrorMessage> undeclaredThrowableException(UndeclaredThrowableException exception) {
        log.error(exception.getMessage(), exception);
        return new ResponseEntity<>(new ErrorMessage().error("Server Error"), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
