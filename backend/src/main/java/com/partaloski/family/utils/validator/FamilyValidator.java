package com.partaloski.family.utils.validator;

import com.partaloski.common.domain.Family;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.family.model.FamilyRequestModel;

import static com.partaloski.common.utils.common.Constants.FAMILY_NAME_PATTERN;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.family.utils.constants.ExceptionStringsConstants.NOT_VALID_FAMILY_NAME;
import static com.partaloski.family.utils.constants.ExceptionStringsConstants.NOT_VALID_FAMILY_NAME_TAKEN;
import static java.util.Objects.isNull;

public class FamilyValidator {
    private FamilyValidator() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateFamily(FamilyRequestModel familyRequestModel) throws NotValidException {
        if(!isFamilyNameValid(familyRequestModel.getName())){
            throw new NotValidException(
                    String.format(NOT_VALID_FAMILY_NAME, familyRequestModel.getName())
            );
        }

        var familyByName = Family.findByFamilyName(familyRequestModel.getName());

        if(familyByName.isPresent()){
            throw new NotValidException(
                    String.format(NOT_VALID_FAMILY_NAME_TAKEN, familyRequestModel.getName())
            );
        }
    }

    private static boolean isFamilyNameValid(String familyName){
        return !isNull(familyName) && FAMILY_NAME_PATTERN.matcher(familyName).matches();
    }
}
