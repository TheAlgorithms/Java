package com.thealgorithms.conversions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AnyBaseToAnyBaseTest {

    @Test
    void testValidForBase() {
        assertTrue(AnyBaseToAnyBase.validForBase("1010", 2));
        assertTrue(AnyBaseToAnyBase.validForBase("FF", 16));
        assertTrue(AnyBaseToAnyBase.validForBase("Z", 36));
        assertFalse(AnyBaseToAnyBase.validForBase("102", 2));
        assertFalse(AnyBaseToAnyBase.validForBase("G", 16));
        assertFalse(AnyBaseToAnyBase.validForBase("", 10));
    }

    @Test
    void testValidForBaseLowercase() {
        assertTrue(AnyBaseToAnyBase.validForBase("ff", 16));
        assertTrue(AnyBaseToAnyBase.validForBase("Ff", 16));
        assertTrue(AnyBaseToAnyBase.validForBase("z", 36));
        assertFalse(AnyBaseToAnyBase.validForBase("g", 16));
        assertFalse(AnyBaseToAnyBase.validForBase("\u0131", 19));
        assertFalse(AnyBaseToAnyBase.validForBase("\u017f", 29));
    }

    @Test
    void testBase2Base() {
        assertEquals("255", AnyBaseToAnyBase.base2base("FF", 16, 10));
        assertEquals("FF", AnyBaseToAnyBase.base2base("255", 10, 16));
        assertEquals("1010", AnyBaseToAnyBase.base2base("10", 10, 2));
        assertEquals("10", AnyBaseToAnyBase.base2base("1010", 2, 10));
        assertEquals("0", AnyBaseToAnyBase.base2base("0", 10, 2));
        assertEquals("35", AnyBaseToAnyBase.base2base("Z", 36, 10));
        assertEquals("Z", AnyBaseToAnyBase.base2base("35", 10, 36));
    }

    @Test
    void testBase2BaseLowercase() {
        assertEquals("255", AnyBaseToAnyBase.base2base("ff", 16, 10));
        assertEquals("255", AnyBaseToAnyBase.base2base("Ff", 16, 10));
        assertEquals("35", AnyBaseToAnyBase.base2base("z", 36, 10));
    }

    @Test
    void testRoundTrip() {
        for (int base = 2; base <= 36; base++) {
            String converted = AnyBaseToAnyBase.base2base("12345", 10, base);
            assertTrue(AnyBaseToAnyBase.validForBase(converted, base));
            assertEquals("12345", AnyBaseToAnyBase.base2base(converted, base, 10));
        }
    }
}
