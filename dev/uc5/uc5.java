package dev.uc5;

interface MeasurementUnit {
    double toBaseUnit(double value);
}

enum LengthUnit implements MeasurementUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(0.0328084);

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    public double toBaseUnit(double value) {
        return value * factor;
    }
}

enum VolumeUnit implements MeasurementUnit {
    LITERS(1.0),
    GALLONS(3.78);

    private final double factor;

    VolumeUnit(double factor) {
        this.factor = factor;
    }

    public double toBaseUnit(double value) {
        return value * factor;
    }
}

class Quantity<T extends MeasurementUnit> {

    private final double value;
    private final T unit;

    public Quantity(double value, T unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    private double toBase() {
        return unit.toBaseUnit(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Quantity)) return false;

        Quantity<?> other = (Quantity<?>) obj;

        if (!this.unit.getClass().equals(other.unit.getClass())) {
            return false;
        }

        return Math.abs(this.toBase() - other.toBase()) < 0.0001;
    }
}

public class uc5 {
    public static void main(String[] args) {

        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.YARDS);
        Quantity<LengthUnit> q2 = new Quantity<>(3.0, LengthUnit.FEET);

        System.out.println(q1.equals(q2));

        Quantity<VolumeUnit> v1 = new Quantity<>(1.0, VolumeUnit.GALLONS);
        Quantity<VolumeUnit> v2 = new Quantity<>(3.78, VolumeUnit.LITERS);

        System.out.println(v1.equals(v2));

        System.out.println(q1.equals(v1)); 
    }
}