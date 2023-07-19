package com.partaloski.manufacturer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.partaloski.common.model.function.FunctionRequest;
import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RegisterForReflection
public class ManufacturerSearchFunctionRequest extends FunctionRequest {
    @JsonProperty("queryStringParameters")
    ManufacturerQueryModel queryParams;
}
