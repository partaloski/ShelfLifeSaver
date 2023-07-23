package com.partaloski.user.service.impl;

import static com.partaloski.common.domain.User.findUserByEmailOrUsername;
import static com.partaloski.common.utils.common.CommonExceptionConstants.*;

import static java.util.Objects.isNull;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.domain.Family;
import com.partaloski.common.domain.User;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.user.UserDetailsModel;
import com.partaloski.common.service.AuthService;
import com.partaloski.user.model.user.UserRegistrationModel;
import com.partaloski.user.service.UserService;
import com.partaloski.user.utils.mapper.UserMapper;
import com.partaloski.user.utils.validator.UserValidator;

import io.quarkus.elytron.security.common.BcryptUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserServiceImpl implements UserService {
    @Inject AuthService authService;

    @Inject ObjectMapper objectMapper;

    @Override
    public UUID register(UserRegistrationModel userRegistrationModel)
            throws AlreadyExistsException, NotValidException {
        UserValidator.validateUserRegistration(userRegistrationModel);

        return User.saveUser(userRegistrationModel).getId();
    }

    @Override
    public UserDetailsModel getUserDetails(String token)
            throws JsonProcessingException, NotFoundException {
        var decodedJwt = authService.decodeToken(token);

        var userModel = objectMapper.readValue(decodedJwt.getSubject(), UserDetailsModel.class);

        return getUserDetails(userModel.getId());
    }

    private User findById(UUID id) throws NotFoundException {
        return User.findUserById(id)
                .orElseThrow(
                        () ->
                                new NotFoundException(
                                        String.format(NOT_FOUND_USER_WITH_ID, id.toString())));
    }

    @Override
    public UserDetailsModel getUserDetails(UUID id) throws NotFoundException {
        var user = findById(id);

        return UserMapper.mapToModel(user);
    }

    @Override
    public TokenResponseContext login(String usernameOrEmail, String password)
            throws BadRequestException, NotFoundException, JsonProcessingException {
        User user =
                findUserByEmailOrUsername(usernameOrEmail)
                        .orElseThrow(() -> new NotFoundException(NOT_FOUND_USER_WITH_USER_AUTH));

        if (!BcryptUtil.matches(password, user.getPassword())) {
            throw new BadRequestException(BAD_REQUEST_USER_FAILED_AUTHORIZATION);
        } else {
            return authService.generateTokenResponse(user);
        }
    }

    @Override
    public TokenResponseContext refreshToken(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException {
        return authService.validateAndRefreshTokens(token);
    }

    @Override
    public void setFamilyForUser(UUID userId, Family family) throws NotFoundException {
        var user = findById(userId);

        user.setFamily(family);

        user.persist();
    }

    @Override
    public User findUserByToken(String token) throws JsonProcessingException, NotFoundException {
        DecodedJWT decodedJWT = authService.decodeToken(token);

        UserDetailsModel userModel =
                objectMapper.readValue(decodedJWT.getSubject(), UserDetailsModel.class);

        return User.findUserById(userModel.getId())
                .orElseThrow(
                        () ->
                                new NotFoundException(
                                        String.format(NOT_FOUND_USER_WITH_ID, userModel.getId())));
    }

    @Override
    public List<User> findUsersForUserFamily(String token)
            throws NotFoundException, JsonProcessingException {
        var user = findUserByToken(token);

        if (isNull(user.getFamily())) {
            return Collections.singletonList(user);
        }

        return User.findAllByFamily(user.getFamily());
    }
}
