package com.partaloski.manufacturer.service.impl;

import static com.partaloski.manufacturer.utils.constants.ExceptionConstants.NOT_FOUND_MANUFACTURER_BY_ID;

import static java.util.Objects.isNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.domain.Manufacturer;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.manufacturer.model.ManufacturerModel;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.service.ManufacturerService;
import com.partaloski.manufacturer.utils.mapper.ManufacturerMapper;
import com.partaloski.manufacturer.utils.validator.ManufacturerValidator;
import com.partaloski.user.service.UserService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ManufacturerServiceImpl implements ManufacturerService {
    @Inject UserService userService;

    @Override
    public Manufacturer findById(UUID id) {
        return Manufacturer.findById(id)
                .orElseThrow(
                        () ->
                                new jakarta.ws.rs.NotFoundException(
                                        String.format(NOT_FOUND_MANUFACTURER_BY_ID, id)));
    }

    @Override
    public List<ManufacturerModel> getAll(String nameParam) {
        var manufacturerList = Manufacturer.findAllByNameLike(nameParam);

        return ManufacturerMapper.mapAllToModel(manufacturerList);
    }

    @Override
    public void addManufacturer(String token, ManufacturerRequestModel manufacturerRequestModel)
            throws NotValidException, NotFoundException, JsonProcessingException {
        ManufacturerValidator.validateManufacturer(manufacturerRequestModel);

        var user = userService.findUserByToken(token);

        Manufacturer.saveManufacturer(manufacturerRequestModel, user);
    }
}
