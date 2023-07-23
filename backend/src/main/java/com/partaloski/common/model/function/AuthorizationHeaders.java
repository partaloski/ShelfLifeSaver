package com.partaloski.common.model.function;

import static com.partaloski.common.utils.common.ParameterConstants.AUTH_HEADER;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorizationHeaders {
    @JsonProperty(AUTH_HEADER)
    private String authorization;
}
