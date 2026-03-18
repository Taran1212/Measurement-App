package dev.uc5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Testuc5 {

    @Test
    void testVolume_GallonToLiter() {
        assertTrue(new Quantity<>(1.0, VolumeUnit.GALLONS)
                .equals(new Quantity<>(3.78, VolumeUnit.LITERS)));
    }

    @Test
    void testVolume_LiterToGallon() {
        assertTrue(new Quantity<>(3.78, VolumeUnit.LITERS)
                .equals(new Quantity<>(1.0, VolumeUnit.GALLONS)));
    }

    @Test
    void testVolume_NotEqual() {
        assertFalse(new Quantity<>(1.0, VolumeUnit.GALLONS)
                .equals(new Quantity<>(1.0, VolumeUnit.LITERS)));
    }

    @Test
    void testLengthStillWorks() {
        assertTrue(new Quantity<>(1.0, LengthUnit.YARDS)
                .equals(new Quantity<>(3.0, LengthUnit.FEET)));
    }

    @Test
    void testLengthVsVolume_ShouldNotBeEqual() {
        assertFalse(new Quantity<>(1.0, LengthUnit.FEET)
                .equals(new Quantity<>(1.0, VolumeUnit.GALLONS)));
    }

    @Test
    void testSameReference() {
        Quantity<VolumeUnit> q = new Quantity<>(1.0, VolumeUnit.GALLONS);
        assertTrue(q.equals(q));
    }

    @Test
    void testNullComparison() {
        Quantity<VolumeUnit> q = new Quantity<>(1.0, VolumeUnit.GALLONS);
        assertFalse(q.equals(null));
    }

    @Test
    void testNullUnit() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(1.0, null);
        });
    }
}