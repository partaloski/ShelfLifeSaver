package com.partaloski.family.service.impl;

import static com.partaloski.family.utils.constants.ExceptionStringsConstants.NOT_FOUND_FAMILY_WITH_CODE;
import static com.partaloski.family.utils.constants.ExceptionStringsConstants.NOT_FOUND_FAMILY_WITH_ID;

import static java.util.Objects.isNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.domain.Family;
import com.partaloski.common.domain.User;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.service.JwtService;
import com.partaloski.family.model.FamilyModel;
import com.partaloski.family.model.FamilyRequestModel;
import com.partaloski.family.service.FamilyService;
import com.partaloski.family.utils.mapper.FamilyMapper;
import com.partaloski.family.utils.validator.FamilyValidator;
import com.partaloski.user.service.UserService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FamilyServiceImpl implements FamilyService {
    @Inject JwtService jwtService;

    @Inject ObjectMapper objectMapper;

    @Inject UserService userService;

    @Override
    public FamilyModel getUserFamily(String token)
            throws JsonProcessingException, NotFoundException {
        var user = userService.findUserByToken(token);

        var family =
                !isNull(user.getFamilyId())
                        ? Family.findById(user.getFamilyId())
                                .orElseThrow(
                                        () ->
                                                new NotFoundException(
                                                        String.format(
                                                                NOT_FOUND_FAMILY_WITH_ID,
                                                                user.getFamilyId())))
                        : null;

        return isNull(family) ? null : FamilyMapper.mapToModel(family);
    }

    @Override
    @Transactional
    public FamilyModel createFamily(FamilyRequestModel familyRequestModel, String token)
            throws NotValidException, NotFoundException, JsonProcessingException {
        FamilyValidator.validateFamily(familyRequestModel);

        var family = Family.createFamily(familyRequestModel);
        var user = userService.findUserByToken(token);

        clearUserFamily(token);

        User.setFamilyForUser(user, family);

        return FamilyMapper.mapToModel(family);
    }

    @Override
    public void addUserToFamily(String token, String code)
            throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
        var familiesWithToken = userService.findUsersForUserFamily(token);
        var family = findByCode(code);

        User.deleteUserFamilyAndSetNewFamily(user, familiesWithToken, family);
    }

    @Override
    public void clearUserFamily(String token) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
        var familiesWithToken = userService.findUsersForUserFamily(token);

        User.deleteUserFamilyAndFamily(user, familiesWithToken);
    }

    private Family findByCode(String code) throws NotFoundException {
        return Family.findByCode(code)
                .orElseThrow(
                        () ->
                                new NotFoundException(
                                        String.format(NOT_FOUND_FAMILY_WITH_CODE, code)));
    }
}
