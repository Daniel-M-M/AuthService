package com.daniel.auth_service.mapper;

import com.daniel.auth_service.model.LoginUserRequest;
import com.daniel.auth_service.model.Token;
import com.daniel.auth_service.service.model.LoginRequest;
import com.daniel.auth_service.service.model.LoginResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthenticationMapper {

    LoginRequest fromLoginUserRequestToLoginRequest (LoginUserRequest loginUserRequest);

    @Mapping(target = "jwtToken", source = "token")
    Token fromLoginResponseToToken (LoginResponse loginResponse);

}
