package com.partaloski.user.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.domain.Family;
import com.partaloski.common.domain.User;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.user.UserDetailsModel;
import com.partaloski.user.model.user.UserRegistrationModel;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UUID register(UserRegistrationModel userRegistrationModel)
            throws AlreadyExistsException, NotValidException;

    UserDetailsModel getUserDetails(String token) throws JsonProcessingException, NotFoundException;

    UserDetailsModel getUserDetails(UUID id) throws NotFoundException;

    TokenResponseContext login(String username, String password)
            throws BadRequestException, JsonProcessingException, NotFoundException;

    TokenResponseContext refreshToken(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException;

    void setFamilyForUser(UUID userId, Family family) throws NotFoundException;

    User findUserByToken(String token) throws JsonProcessingException, NotFoundException;

    List<User> findUsersForUserFamily(String token)
            throws NotFoundException, JsonProcessingException;
}
