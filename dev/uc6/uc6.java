package dev.uc6;

public class uc6 {

    public enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double conversionFactor;

        LengthUnit(double value) {
            this.conversionFactor = value;
        }

        public double getConversionFactor() {
            return this.conversionFactor;
        }
    }

    public static class QuantityLength {

        private final LengthUnit unit;
        private final double value;

        public QuantityLength(LengthUnit unit, double value) {
            if (Double.isNaN(value) || unit == null) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        private double convertToBaseUnit() {
            return this.value * unit.getConversionFactor();
        }

        public QuantityLength convertTo(LengthUnit targetUnit) {

            if (targetUnit == null) {
                throw new IllegalArgumentException("Invalid unit");
            }

            double baseValue = this.convertToBaseUnit();
            double convertedValue = baseValue / targetUnit.getConversionFactor();

            return new QuantityLength(targetUnit, convertedValue);
        }

        public QuantityLength add(QuantityLength other) {

            if (other == null) {
                throw new IllegalArgumentException("Null input");
            }

            double thisBase = this.convertToBaseUnit();
            double otherBase = other.convertToBaseUnit();

            double sum = thisBase + otherBase;

            double result = sum / this.unit.getConversionFactor();

            return new QuantityLength(this.unit, result);
        }

        public double getValue() {
            return value;
        }

        public LengthUnit getUnit() {
            return unit;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj)
                return true;

            if (obj == null || getClass() != obj.getClass())
                return false;

            QuantityLength other = (QuantityLength) obj;

            double thisBase = this.convertToBaseUnit();
            double otherBase = other.convertToBaseUnit();

            return Math.abs(thisBase - otherBase) < 0.0001;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(convertToBaseUnit());
        }
    }
}