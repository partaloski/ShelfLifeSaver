package com.partaloski.common.model.function;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FunctionRequest {
    private AuthorizationHeaders headers;
    private String body;
    private String path;
    private String httpMethod;
}
