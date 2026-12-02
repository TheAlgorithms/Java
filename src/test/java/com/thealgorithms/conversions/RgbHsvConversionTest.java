package com.thealgorithms.conversions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RgbHsvConversionTest {

    // Expected values taken from https://www.rapidtables.com/convert/color/hsv-to-rgb.html
    @ParameterizedTest
    @CsvSource({"0, 0, 0, 0, 0, 0", "0, 0, 1, 255, 255, 255", "0, 1, 1, 255, 0, 0", "60, 1, 1, 255, 255, 0", "120, 1, 1, 0, 255, 0", "240, 1, 1, 0, 0, 255", "300, 1, 1, 255, 0, 255", "180, 0.5, 0.5, 64, 128, 128", "234, 0.14, 0.88, 193, 196, 224", "330, 0.75, 0.5, 128, 32, 80"})
    void testHsvToRgb(double hue, double saturation, double value, int red, int green, int blue) {
        assertArrayEquals(new int[] {red, green, blue}, RgbHsvConversion.hsvToRgb(hue, saturation, value));
    }

    // Small deviations are expected because the RGB components are integers.
    @ParameterizedTest
    @CsvSource({"0, 0, 0, 0, 0, 0", "255, 255, 255, 0, 0, 1", "255, 0, 0, 0, 1, 1", "255, 255, 0, 60, 1, 1", "0, 255, 0, 120, 1, 1", "0, 0, 255, 240, 1, 1", "255, 0, 255, 300, 1, 1", "64, 128, 128, 180, 0.5, 0.5", "193, 196, 224, 234, 0.14, 0.88", "128, 32, 80, 330, 0.75, 0.5"})
    void testRgbToHsv(int red, int green, int blue, double hue, double saturation, double value) {
        double[] hsv = RgbHsvConversion.rgbToHsv(red, green, blue);
        assertEquals(hue, hsv[0], 0.2);
        assertEquals(saturation, hsv[1], 0.002);
        assertEquals(value, hsv[2], 0.002);
    }

    @ParameterizedTest
    @CsvSource({"0, 1, 1", "60, 0.5, 0.75", "200, 0.3, 0.6", "359, 1, 0.5"})
    void testRoundTrip(double hue, double saturation, double value) {
        int[] rgb = RgbHsvConversion.hsvToRgb(hue, saturation, value);
        double[] hsv = RgbHsvConversion.rgbToHsv(rgb[0], rgb[1], rgb[2]);
        assertEquals(hue, hsv[0], 1.0);
        assertEquals(saturation, hsv[1], 0.01);
        assertEquals(value, hsv[2], 0.01);
    }

    @Test
    void testHsvToRgbRejectsOutOfRangeValues() {
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(-1, 0.5, 0.5));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(361, 0.5, 0.5));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(180, -0.1, 0.5));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(180, 1.1, 0.5));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(180, 0.5, -0.1));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(180, 0.5, 1.1));
    }

    @Test
    void testRgbToHsvRejectsOutOfRangeValues() {
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(-1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(256, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, 256, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, 0, -1));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, 0, 256));
    }
}
