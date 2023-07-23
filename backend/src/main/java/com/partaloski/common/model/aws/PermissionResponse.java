package com.partaloski.common.model.aws;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class PermissionResponse {
    private UUID id;
    private String name;
    private Boolean enabled;
    private String group;

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PermissionResponse)) {
            return false;
        }
        PermissionResponse response = (PermissionResponse) obj;
        return response.getId().equals(getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, enabled, group);
    }
}
