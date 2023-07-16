package com.partaloski.manufacturer.service.impl;

import com.partaloski.common.domain.Manufacturer;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.manufacturer.model.ManufacturerModel;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.service.ManufacturerService;
import com.partaloski.manufacturer.utils.mapper.ManufacturerMapper;
import com.partaloski.manufacturer.utils.validator.ManufacturerValidator;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

import static java.util.Objects.isNull;

@ApplicationScoped
public class ManufacturerServiceImpl implements ManufacturerService {
    @Override
    public List<ManufacturerModel> getAll(String nameParam) {
        if(isNull(nameParam)){
            nameParam = "";
        }

        var manufacturerList = Manufacturer.findAllByNameLike(nameParam);

        return ManufacturerMapper.mapAllToModel(manufacturerList);
    }

    @Override
    public void addManufacturer(ManufacturerRequestModel manufacturerRequestModel) throws NotValidException {
        ManufacturerValidator.validateManufacturer(manufacturerRequestModel);

        Manufacturer.saveManufacturer(manufacturerRequestModel);
    }
}
