package com.partaloski.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.exception.AlreadyExistsException;
import com.partaloski.exception.BadRequestException;
import com.partaloski.exception.NotFoundException;
import com.partaloski.exception.NotValidException;
import com.partaloski.model.auth.TokenResponseContext;
import com.partaloski.model.user.UserDetailsModel;
import com.partaloski.model.user.UserRegistrationModel;

import java.util.UUID;

public interface UserService {
    UUID register(UserRegistrationModel userRegistrationModel) throws AlreadyExistsException, NotValidException;
    UserDetailsModel getUserDetails(String token) throws JsonProcessingException;
    UserDetailsModel getUserDetails(UUID id) throws NotFoundException;
    TokenResponseContext login(String username, String password) throws BadRequestException, JsonProcessingException, NotFoundException;

    TokenResponseContext refreshToken(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException;
}
