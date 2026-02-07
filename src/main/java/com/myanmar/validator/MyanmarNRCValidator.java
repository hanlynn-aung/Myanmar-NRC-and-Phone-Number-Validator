package com.myanmar.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class MyanmarNRCValidator implements ConstraintValidator<MyanmarNRC, String> {

    // Format: [State Code]/[Township Code]([Type])[Number]
    // Example: 12/Tamana(N)123456

    // 1. State Code: 1-14
    // 2. Slash: /
    // 3. Township Code: 3-9 letters (English)
    // 4. Type: (N), (E), (P), (A), (F), (TH), (G) - typically
    // 5. Number: 6 digits

    // Support both English letters and Myanmar Unicode characters (\u1000-\u109F)
    private static final String NRC_REGEX = "^([1-9]|1[0-4])/[A-Za-z\u1000-\u109F]{3,9}\\((N|E|P|A|F|TH|G|n|e|p|a|f|th|g)\\)[0-9]{6}$";
    private static final Pattern PATTERN = Pattern.compile(NRC_REGEX);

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

        // Normalize Myanmar numerals to ASCII before validation
        String normalized = normalizeMyanmarNumerals(value);
        return PATTERN.matcher(normalized).matches();
    }
}
