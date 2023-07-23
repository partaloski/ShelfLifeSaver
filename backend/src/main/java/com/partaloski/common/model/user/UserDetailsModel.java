package com.partaloski.common.model.user;

import io.quarkus.runtime.annotations.RegisterForReflection;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@RegisterForReflection
public class UserDetailsModel {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
}
