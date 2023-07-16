package com.partaloski.family.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.family.model.FamilyModel;
import com.partaloski.family.model.FamilyRequestModel;

import java.util.UUID;

public interface FamilyService {
    FamilyModel getUserFamily(String token) throws JsonProcessingException, NotFoundException;

    FamilyModel createFamily(FamilyRequestModel familyRequestModel, String token)
            throws NotValidException, NotFoundException, JsonProcessingException;

    void addUserToFamily(String token, String code) throws NotFoundException, JsonProcessingException;
    void clearUserFamily(String token) throws NotFoundException, JsonProcessingException;
}
