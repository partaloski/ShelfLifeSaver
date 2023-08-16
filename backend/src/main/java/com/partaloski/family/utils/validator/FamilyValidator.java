package com.partaloski.family.utils.validator;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.common.utils.common.Constants.FAMILY_NAME_PATTERN;
import static com.partaloski.family.utils.constants.ExceptionStringsConstants.NOT_VALID_FAMILY_NAME;
import static com.partaloski.family.utils.constants.ExceptionStringsConstants.ALREADY_EXISTS_FAMILY_NAME_TAKEN;

import static java.util.Objects.isNull;

import com.partaloski.common.domain.Family;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.family.model.FamilyRequestModel;

public class FamilyValidator {
    private FamilyValidator() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateFamily(FamilyRequestModel familyRequestModel)
            throws NotValidException, AlreadyExistsException {
        if (!isFamilyNameValid(familyRequestModel.getName())) {
            throw new NotValidException(
                    String.format(NOT_VALID_FAMILY_NAME, familyRequestModel.getName()));
        }

        var familyByName = Family.findByFamilyName(familyRequestModel.getName());

        if (familyByName.isPresent()) {
            throw new AlreadyExistsException(
                    String.format(ALREADY_EXISTS_FAMILY_NAME_TAKEN, familyRequestModel.getName()));
        }
    }

    private static boolean isFamilyNameValid(String familyName) {
        return !isNull(familyName) && FAMILY_NAME_PATTERN.matcher(familyName).matches();
    }
}
