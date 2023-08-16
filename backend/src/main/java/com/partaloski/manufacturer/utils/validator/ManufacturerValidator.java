package com.partaloski.manufacturer.utils.validator;

import static com.partaloski.manufacturer.utils.constants.ExceptionConstants.NOT_VALID_MANUFACTURER_NAME;
import static com.partaloski.manufacturer.utils.constants.ExceptionConstants.ALREADY_EXISTS_MANUFACTURER_NAME_TAKEN;

import static java.util.Objects.isNull;

import com.partaloski.common.domain.Manufacturer;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.utils.common.CommonExceptionConstants;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;

public class ManufacturerValidator {
    private ManufacturerValidator() {
        throw new IllegalStateException(CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateManufacturer(ManufacturerRequestModel requestModel)
            throws NotValidException, AlreadyExistsException {
        validateManufacturerName(requestModel.getName());
    }

    private static void validateManufacturerName(String name)
            throws NotValidException, AlreadyExistsException {
        if(isNull(name) || name.length() > 30){
            throw new NotValidException(
                    String.format(NOT_VALID_MANUFACTURER_NAME, name)
            );
        }

        var manufacturerByName = Manufacturer.findByName(name);

        if(manufacturerByName.isPresent()){
            throw new AlreadyExistsException(
                    String.format(ALREADY_EXISTS_MANUFACTURER_NAME_TAKEN, name)
            );
        }
    }
}
