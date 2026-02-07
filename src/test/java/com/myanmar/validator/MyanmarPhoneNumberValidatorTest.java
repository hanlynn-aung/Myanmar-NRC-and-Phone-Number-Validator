package com.myanmar.validator;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.Set;
import jakarta.validation.ConstraintViolation;

public class MyanmarPhoneNumberValidatorTest {

    private static Validator validator;

    @BeforeAll
    public static void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private static class TestBean {
        @MyanmarPhoneNumber
        String phoneNumber;

        TestBean(String p) {
            this.phoneNumber = p;
        }
    }

    private boolean isValid(String number) {
        Set<ConstraintViolation<TestBean>> violations = validator.validate(new TestBean(number));
        return violations.isEmpty();
    }

    @Test
    public void testValidPhoneNumbers() {
        assertTrue(isValid("09971234567")); // Ooredoo
        assertTrue(isValid("09250123456")); // MPT
        assertTrue(isValid("09420012345")); // MPT
        assertTrue(isValid("09791234567")); // Atom/Telenor
        assertTrue(isValid("09691234567")); // MyTel
        assertTrue(isValid("+959971234567")); // With Country Code
    }

    @Test
    public void testInvalidPhoneNumbers() {
        assertFalse(isValid("0912345")); // Too short
        assertFalse(isValid("0999999999999")); // Too long
        assertFalse(isValid("0123456789")); // Wrong start
        assertFalse(isValid("abcdefg")); // Not digits
    }

    @Test
    public void testMyanmarNumerals() {
        // Testing with Myanmar numerals (၀-၉) - all Myanmar
        assertTrue(isValid("၀၉၉၇၁၂၃၄၅၆၇")); // Ooredoo (all Myanmar digits)
        assertTrue(isValid("၀၉၂၅၀၁၂၃၄၅၆")); // MPT
        assertTrue(isValid("+၉၅၉၉၇၁၂၃၄၅၆၇")); // With country code
    }

    @Test
    public void testMixedFormatsRejected() {
        // Mixed formats should be rejected
        assertFalse(isValid("09၉၇၁၂၃၄၅၆၇")); // Mixed: 09 + Myanmar digits
        assertFalse(isValid("၀9971234567")); // Mixed: Myanmar 0 + ASCII rest
        assertFalse(isValid("+959၉၇၁၂၃၄၅၆၇")); // Mixed in number part
    }
}
