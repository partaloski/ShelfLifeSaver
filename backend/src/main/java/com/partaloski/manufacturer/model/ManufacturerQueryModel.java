package com.partaloski.manufacturer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.partaloski.manufacturer.utils.constants.ParameterConstants.MANUFACTURER_NAME_SEARCH_PARAM;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RegisterForReflection
public class ManufacturerQueryModel {
    @JsonProperty(MANUFACTURER_NAME_SEARCH_PARAM)
    String searchParam;
}
