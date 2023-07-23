package com.partaloski.common.utils.common;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import java.util.regex.Pattern;

public class Constants {
    private Constants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final int METHOD_REGION = 3;
    public static final int METHOD_AWS_ACCOUNT = 4;
    public static final int METHOD_REST_API_ID = 0;
    public static final int METHOD_STAGE = 1;
    public static final int METHOD_HTTP_REQUEST_VALUE = 2;
    public static final int METHOD_RESOURCE_PATH = 5;
    public static final int METHOD_ENDPOINT_URL = 1;
    public static final int FAMILY_CODE_LENGTH = 10;
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String AWS_SECRET_ACCESS_KEY = "AWS_SECRET_ACCESS_KEY";
    public static final String AWS_ACCESS_KEY_ID = "AWS_ACCESS_KEY_ID";
    public static final String AWS_SESSION_TOKEN = "AWS_SESSION_TOKEN";
    public static final String AWS_REGION = "AWS_REGION";
    public static final String AWS_DEFAULT_REGION = "AWS_DEFAULT_REGION";
    public static final Long ACCESS_TOKEN_VALID_FOR_MILLISECONDS = 86400000L;
    public static final Long REFRESH_TOKEN_VALID_FOR_MILLISECONDS =
            30L * ACCESS_TOKEN_VALID_FOR_MILLISECONDS;
    public static final Pattern USERNAME_PATTERN =
            Pattern.compile("^(?=.{6,30}$)(?!.*[_.-]{2})[a-z0-9._-]+$");
    public static final Pattern SPECIAL_CHARACTER_PATTERN =
            Pattern.compile("^(.*[_.-]{1})+[a-z0-9._-]+$");
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^\\S+@\\S+\\.\\S{2,4}$");
    public static final Pattern PASSWORD_PATTERN =
            Pattern.compile(
                    "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");
    public static final Pattern FAMILY_NAME_PATTERN = Pattern.compile("^[A-Za-z\\d\\s]{3,30}$");
    public static final String ALL_CAPITAL_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    public static final String PRODUCT_PLACEHOLDER_THUMBNAIL_URL =
            "https://cdn.icon-icons.com/icons2/3277/PNG/512/salad_bowl_food_vegetables_vegan_healthy_food_icon_208011.png";
    public static final String OK = "OK";
}
