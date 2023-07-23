package com.partaloski.family.utils.mapper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import com.partaloski.common.domain.Family;
import com.partaloski.family.model.FamilyModel;

public class FamilyMapper {
    private FamilyMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static FamilyModel mapToModel(Family family) {
        return FamilyModel.builder()
                .id(family.getId())
                .name(family.getName())
                .code(family.getCode())
                .build();
    }
}
