package com.partaloski.manufacturer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.domain.Manufacturer;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.manufacturer.model.ManufacturerModel;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.model.ManufacturerSortType;

import java.util.List;
import java.util.UUID;

public interface ManufacturerService {
    Manufacturer findById(UUID id) throws NotFoundException;

    List<ManufacturerModel> getAll(String nameParam, ManufacturerSortType sortType);

    ManufacturerModel addManufacturer(String token, ManufacturerRequestModel manufacturerRequestModel)
            throws NotValidException, NotFoundException, JsonProcessingException, AlreadyExistsException;
}
