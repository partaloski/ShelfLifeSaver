package com.partaloski.family.utils.mapper;

import com.partaloski.common.domain.Family;
import com.partaloski.family.model.FamilyModel;

import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class FamilyMapper {
    private FamilyMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static FamilyModel mapToModel(Family family){
        return FamilyModel.builder()
                .id(family.getId())
                .name(family.getName())
                .code(family.getCode())
                .build();
    }
}
