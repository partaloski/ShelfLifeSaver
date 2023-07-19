package com.partaloski.common.model.function;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import static java.util.Objects.isNull;

@Data
@NoArgsConstructor
@RegisterForReflection
@Builder
public class FunctionResponse {
    String body;
    int statusCode;
    Map<String, String> headers;
    Boolean isBase64Encoded;

    public FunctionResponse(String body, int statusCode, Map<String, String> headers, Boolean isBase64Encoded) {
        this.body = body;
        this.statusCode = statusCode;
        if(!isNull(headers)){
            this.headers = headers;
        }
        else{
            this.headers = new HashMap<>();
        }
        this.isBase64Encoded = isBase64Encoded;
    }
}
