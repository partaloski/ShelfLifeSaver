package com.partaloski.user.model.request;

import com.partaloski.common.model.common.AuthorizationHeaders;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserManagementFunctionRequest {
    private AuthorizationHeaders headers;
    private String body;
    private String path;
    private String httpMethod;
}
