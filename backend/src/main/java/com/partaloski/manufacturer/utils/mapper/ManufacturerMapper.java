package com.partaloski.manufacturer.utils.mapper;

import com.partaloski.common.domain.Manufacturer;
import com.partaloski.common.utils.common.CommonExceptionConstants;
import com.partaloski.manufacturer.model.ManufacturerModel;

import java.util.List;

public class ManufacturerMapper {
    private ManufacturerMapper() {
        throw new IllegalStateException(
                CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static ManufacturerModel mapToModel(Manufacturer manufacturer) {
        return ManufacturerModel.builder()
                .id(manufacturer.getId())
                .name(manufacturer.getName())
                .createdAt(manufacturer.getCreatedAt())
                .build();
    }

    public static List<ManufacturerModel> mapAllToModel(List<Manufacturer> manufacturerList) {
        return manufacturerList.stream().map(ManufacturerMapper::mapToModel).toList();
    }
}
