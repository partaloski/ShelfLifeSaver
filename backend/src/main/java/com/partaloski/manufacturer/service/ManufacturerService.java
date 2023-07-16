package com.partaloski.manufacturer.service;

import com.partaloski.common.exception.NotValidException;
import com.partaloski.manufacturer.model.ManufacturerModel;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;

import java.util.List;

public interface ManufacturerService {
    List<ManufacturerModel> getAll(String nameParam);
    void addManufacturer(ManufacturerRequestModel manufacturerRequestModel) throws NotValidException;
}
