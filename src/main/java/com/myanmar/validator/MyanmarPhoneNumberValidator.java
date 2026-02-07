package com.myanmar.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class MyanmarPhoneNumberValidator implements ConstraintValidator<MyanmarPhoneNumber, String> {

    // Regex patterns for Myanmar Mobile Operators
    // MPT: 0925*, 094*, 095*, 098*, 0920*... (Combined approximation)
    // Telenor/Atom: 097*
    // Ooredoo: 099*
    // MyTel: 096*
    // MEC: 093*

    // Comprehensive regex for MPT, Atom, Ooredoo, Mytel, MEC
    // Starts with 09 or +959
    private static final String MYANMAR_PHONE_REGEX = "^((09|\\+?959)(2[5-7]|3[0-2]|4[0-5]|5[0-9]|6[0-9]|7[5-9]|8[0-9]|9[0-9])[0-9]{5,7})$";

    private static final Pattern PATTERN = Pattern.compile(MYANMAR_PHONE_REGEX);

    /**
     * Check if input contains mixed ASCII and Myanmar numerals
     */
    private boolean hasMixedNumerals(String input) {
        if (input == null)
            return false;

        boolean hasAsciiDigit = false;
        boolean hasMyanmarDigit = false;

        for (char c : input.toCharArray()) {
            if (c >= '0' && c <= '9') {
                hasAsciiDigit = true;
            } else if (c >= '\u1040' && c <= '\u1049') {
                hasMyanmarDigit = true;
            }

            // If both types found, it's mixed
            if (hasAsciiDigit && hasMyanmarDigit) {
                return true;
            }
        }
        return false;
    }

    /**
     * Normalize Myanmar numerals (U+1040 to U+1049) to ASCII digits (0-9)
     */
    private String normalizeMyanmarNumerals(String input) {
        if (input == null)
            return null;

        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (c >= '\u1040' && c <= '\u1049') {
                // Myanmar numeral: convert to ASCII (0-9)
                result.append((char) ('0' + (c - '\u1040')));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }

        // Reject mixed formats
        if (hasMixedNumerals(value)) {
            return false;
        }

        // First normalize Myanmar numerals to ASCII
        String normalized = normalizeMyanmarNumerals(value);
        // Remove spaces and dashes
        normalized = normalized.replaceAll("[\\s-]", "");
        return PATTERN.matcher(normalized).matches();
    }
}
