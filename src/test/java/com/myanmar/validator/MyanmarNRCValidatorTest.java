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

public class MyanmarNRCValidatorTest {

    private static Validator validator;

    @BeforeAll
    public static void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private static class TestBean {
        @MyanmarNRC
        String nrc;

        TestBean(String n) {
            this.nrc = n;
        }
    }

    private boolean isValid(String nrc) {
        Set<ConstraintViolation<TestBean>> violations = validator.validate(new TestBean(nrc));
        return violations.isEmpty();
    }

    @Test
    public void testValidNRC() {
        assertTrue(isValid("12/TAMANA(N)123456"));
        assertTrue(isValid("12/Tamana(N)123456"));
        assertTrue(isValid("9/Pamana(N)123456")); // Single digit state
        assertTrue(isValid("1/KaKha(E)000001"));
        assertTrue(isValid("14/MaMaNa(TH)123456"));
    }

    @Test
    public void testInvalidNRC() {
        assertFalse(isValid("15/Tamana(N)123456")); // Invalid state
        assertFalse(isValid("0/Tamana(N)123456")); // Invalid state 0
        assertFalse(isValid("12/Tamana(X)123456")); // Invalid type
        assertFalse(isValid("12/Tamana(N)12345")); // Short number
        assertFalse(isValid("12/Tamana(N)1234567")); // Long number
        assertFalse(isValid("12-Tamana(N)123456")); // Wrong separator
    }

    @Test
    public void testMyanmarNumeralsAndScript() {
        // Testing with Myanmar numerals (၀-၉) - all Myanmar
        assertTrue(isValid("၁၂/TAMANA(N)၁၂၃၄၅၆")); // All Myanmar numerals
        assertTrue(isValid("၉/Pamana(N)၁၂၃၄၅၆")); // Single digit state with Myanmar numerals

        // Testing with Myanmar script township names - ASCII numerals
        assertTrue(isValid("12/တမန(N)123456")); // Myanmar script township

        // Testing full Myanmar
        assertTrue(isValid("၁၂/တမန(N)၁၂၃၄၅၆")); // Full Myanmar
    }

    @Test
    public void testMixedFormatsRejected() {
        // Mixed formats should be rejected
        assertFalse(isValid("12/TAMANA(N)၁၂၃၄၅၆")); // Mixed: ASCII state + Myanmar number
        assertFalse(isValid("၁၂/TAMANA(N)123456")); // Mixed: Myanmar state + ASCII number
        assertFalse(isValid("1၂/တမန(N)123456")); // Mixed in state code
    }
}
