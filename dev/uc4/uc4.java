package dev.uc4;

enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),     
    YARDS(3.0),             
    CENTIMETERS(0.0328084); 

    private final double toFeetFactor;

    LengthUnit(double toFeetFactor) {
        this.toFeetFactor = toFeetFactor;
    }

    public double toFeet(double value) {
        return value * toFeetFactor;
    }
}

class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    private double toFeet() {
        return unit.toFeet(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof QuantityLength)) return false;

        QuantityLength other = (QuantityLength) obj;

        double thisValue = this.toFeet();
        double otherValue = other.toFeet();

        return Math.abs(thisValue - otherValue) < 0.0001;
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }
}

public class uc4 {
    public static void main(String[] args) {

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength q2 = new QuantityLength(3.0, LengthUnit.FEET);

        System.out.println("Result: " + q1.equals(q2)); // true

        QuantityLength q3 = new QuantityLength(1.0, LengthUnit.CENTIMETERS);
        QuantityLength q4 = new QuantityLength(0.393701, LengthUnit.INCHES);

        System.out.println("Result: " + q3.equals(q4)); // true
    }
}