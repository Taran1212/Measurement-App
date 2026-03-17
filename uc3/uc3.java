package uc3;

public class uc3 {
    public static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(LengthUnit unit, double value) {
            if (unit == null)
                throw new IllegalArgumentException("Illegal value");

            if (Double.isNaN(value)) {
                throw new IllegalArgumentException("Illegal Value");
            }

            this.value = value;
            this.unit = unit;
        }

        @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Quantity)) return false;

        Quantity other = (Quantity) obj;

        double thisInFeet = this.unit.toFeet(this.value);
        double otherInFeet = other.unit.toFeet(other.value);

        return Double.compare(thisInFeet, otherInFeet) == 0;
    }

    }

    public enum LengthUnit {
        FEET(1.0),
        INCH(1 / 12.0);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }
}