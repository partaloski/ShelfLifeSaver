package com.partaloski.common.utils.helper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.common.utils.common.Constants.ALL_CAPITAL_LETTERS;

import java.util.Random;

public class GeneratorHelper {
    private GeneratorHelper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static String generateRandomString(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(ALL_CAPITAL_LETTERS.charAt(random.nextInt(ALL_CAPITAL_LETTERS.length())));
        }

        return sb.toString();
    }
}
