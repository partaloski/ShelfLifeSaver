package com.partaloski.user.utils.validator;

import static com.partaloski.common.utils.common.CommonExceptionConstants.*;
import static com.partaloski.common.utils.common.Constants.*;

import static java.util.Objects.isNull;

import com.partaloski.common.domain.User;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.user.model.user.UserRegistrationModel;

import java.util.regex.Matcher;

public class UserValidator {
    private UserValidator() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateUserRegistration(UserRegistrationModel userRegistrationModel)
            throws AlreadyExistsException, NotValidException {
        if (isUsernameInvalid(userRegistrationModel.getUsername())) {
            throw new NotValidException(NOT_VALID_USER_USERNAME);
        }

        if (isEmailInvalid(userRegistrationModel.getEmail())) {
            throw new NotValidException(NOT_VALID_USER_EMAIL);
        }

        if (isPasswordInvalid(userRegistrationModel.getPassword())) {
            throw new NotValidException(NOT_VALID_USER_PASSWORD);
        }

        var userWithEmail = User.findUserByEmail(userRegistrationModel.getEmail());
        var userWithUsername = User.findUserByUsername(userRegistrationModel.getUsername());

        if (userWithEmail.isPresent()) {
            throw new AlreadyExistsException(
                    String.format(
                            ALREADY_EXISTS_USER_WITH_EMAIL, userRegistrationModel.getEmail()));
        }

        if (userWithUsername.isPresent()) {
            throw new AlreadyExistsException(
                    String.format(
                            ALREADY_EXISTS_USER_WITH_USERNAME,
                            userRegistrationModel.getUsername()));
        }
    }

    public static boolean isPasswordInvalid(String password) {
        if (isNull(password)) return true;
        Matcher passwordMatcher = PASSWORD_PATTERN.matcher(password);
        return !passwordMatcher.matches();
    }

    public static boolean isUsernameInvalid(String username) {
        if (isNull(username)) return true;
        Matcher specialCharacters = SPECIAL_CHARACTER_PATTERN.matcher(username);
        Matcher usernameCharacters = USERNAME_PATTERN.matcher(username);

        if (username.contains("_") || username.contains("-") || username.contains("."))
            return !usernameCharacters.matches() || !specialCharacters.matches();
        else return !usernameCharacters.matches();
    }

    public static boolean isEmailInvalid(String email) {
        if (isNull(email)) return true;
        Matcher emailMatcher = EMAIL_PATTERN.matcher(email);
        return !emailMatcher.matches();
    }
}
