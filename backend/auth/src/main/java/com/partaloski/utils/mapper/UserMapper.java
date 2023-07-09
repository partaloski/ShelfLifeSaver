package com.partaloski.utils.mapper;

import com.partaloski.domain.User;
import com.partaloski.model.user.UserDetailsModel;

import static com.partaloski.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class UserMapper {
    private UserMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static UserDetailsModel mapToModel(User user){
        return UserDetailsModel.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }
}
