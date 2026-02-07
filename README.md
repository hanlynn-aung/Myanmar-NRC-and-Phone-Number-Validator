# Myanmar NRC and Phone Number Validator

A Java library for validating Myanmar National Registration Card (NRC) numbers and Phone Numbers using Jakarta Bean Validation (JSR-380) annotations.

## Installation

### Maven

To use this library, add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.myanmar</groupId>
    <artifactId>myanmar-phonenumber-nrc-validator</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## Usage

### Phone Number Validation

Validates Myanmar mobile phone numbers (MPT, Atom, Ooredoo, MyTel). Supports both ASCII digits (0-9) and Myanmar numerals (၀-၉), but **not mixed** - must be all ASCII or all Myanmar.

Supported formats:
- ASCII: `09xxxxxxxxx` or `+959xxxxxxxxx`
- Myanmar: `၀၉xxxxxxxxx` or `+၉၅၉xxxxxxxxx`

```java
import com.myanmar.validator.MyanmarPhoneNumber;

public class User {
    @MyanmarPhoneNumber
    private String phoneNumber;
}
```

**Valid Examples:**
- `09971234567` ✓ (all ASCII)
- `၀၉၉၇၁၂၃၄၅၆၇` ✓ (all Myanmar)
- `+959971234567` ✓ (all ASCII)
- `+၉၅၉၉၇၁၂၃၄၅၆၇` ✓ (all Myanmar)

**Invalid (Mixed):**
- `09၉၇၁၂၃၄၅၆၇` ✗ (mixed)
- `၀9971234567` ✗ (mixed)

### NRC Validation

Validates Myanmar NRC format: `[State]/[Township]([Type])[Number]`. Supports both English and Myanmar script for township names, and both ASCII digits and Myanmar numerals, but **not mixed** - numerals must be all ASCII or all Myanmar.

Format: `[State]/[Township]([Type])[Number]`
- State: 1-14 (can use ASCII `1-14` or Myanmar `၁-၁၄`)
- Township: English or Myanmar script (e.g., `Tamana` or `တမန`)
- Type: N, E, P, A, F, TH, G
- Number: 6 digits (all ASCII or all Myanmar)

```java
import com.myanmar.validator.MyanmarNRC;

public class User {
    @MyanmarNRC
    private String nrc;
}
```

**Valid Examples:**
- `12/Tamana(N)123456` ✓ (all ASCII)
- `၁၂/တမန(N)၁၂၃၄၅၆` ✓ (all Myanmar)
- `12/တမန(N)123456` ✓ (Myanmar script, ASCII numerals)

**Invalid (Mixed):**
- `12/TAMANA(N)၁၂၃၄၅၆` ✗ (mixed numerals)
- `၁၂/TAMANA(N)123456` ✗ (mixed numerals)
