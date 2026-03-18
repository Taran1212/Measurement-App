package dev.uc6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Testuc6 {

    private static final double EPSILON = 0.0001;

    @Test
    void testAddition_SameUnit_FeetPlusFeet() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1.0);
        uc6.QuantityLength q2 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 2.0);

        uc6.QuantityLength result = q1.add(q2);

        assertEquals(3.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_SameUnit_InchPlusInch() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 6.0);
        uc6.QuantityLength q2 = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 6.0);

        uc6.QuantityLength result = q1.add(q2);

        assertEquals(12.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        uc6.QuantityLength feet = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1.0);
        uc6.QuantityLength inches = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 12.0);

        uc6.QuantityLength result = feet.add(inches);

        assertEquals(2.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_CrossUnit_InchPlusFeet() {
        uc6.QuantityLength inches = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 12.0);
        uc6.QuantityLength feet = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1.0);

        uc6.QuantityLength result = inches.add(feet);

        assertEquals(24.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_CrossUnit_YardPlusFeet() {
        uc6.QuantityLength yard = new uc6.QuantityLength(uc6.LengthUnit.YARDS, 1.0);
        uc6.QuantityLength feet = new uc6.QuantityLength(uc6.LengthUnit.FEET, 3.0);

        uc6.QuantityLength result = yard.add(feet);

        assertEquals(2.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_CrossUnit_CentimeterPlusInch() {
        uc6.QuantityLength cm = new uc6.QuantityLength(uc6.LengthUnit.CENTIMETERS, 2.54);
        uc6.QuantityLength inch = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 1.0);

        uc6.QuantityLength result = cm.add(inch);

        assertEquals(5.08, result.getValue(), 0.01);
    }

    @Test
    void testAddition_Commutativity() {
        uc6.QuantityLength a = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1.0);
        uc6.QuantityLength b = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 12.0);

        uc6.QuantityLength result1 = a.add(b);
        uc6.QuantityLength result2 = b.add(a);

        double r1 = result1.convertTo(uc6.LengthUnit.FEET).getValue();
        double r2 = result2.convertTo(uc6.LengthUnit.FEET).getValue();

        assertEquals(r1, r2, EPSILON);
    }

    @Test
    void testAddition_WithZero() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 5.0);
        uc6.QuantityLength zero = new uc6.QuantityLength(uc6.LengthUnit.INCHES, 0.0);

        uc6.QuantityLength result = q1.add(zero);

        assertEquals(5.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_NegativeValues() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 5.0);
        uc6.QuantityLength q2 = new uc6.QuantityLength(uc6.LengthUnit.FEET, -2.0);

        uc6.QuantityLength result = q1.add(q2);

        assertEquals(3.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_NullSecondOperand() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1.0);

        assertThrows(IllegalArgumentException.class, () -> {
            q1.add(null);
        });
    }

    @Test
    void testAddition_LargeValues() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1e6);
        uc6.QuantityLength q2 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 1e6);

        uc6.QuantityLength result = q1.add(q2);

        assertEquals(2e6, result.getValue(), EPSILON);
    }

    @Test
    void testAddition_SmallValues() {
        uc6.QuantityLength q1 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 0.001);
        uc6.QuantityLength q2 = new uc6.QuantityLength(uc6.LengthUnit.FEET, 0.002);

        uc6.QuantityLength result = q1.add(q2);

        assertEquals(0.003, result.getValue(), EPSILON);
    }
}