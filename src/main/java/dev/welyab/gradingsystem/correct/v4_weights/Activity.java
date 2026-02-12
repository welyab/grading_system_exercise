package dev.welyab.gradingsystem.correct.v4_weights;

import java.math.BigDecimal;

public final class Activity {

    private static final BigDecimal MIN_GRADE = BigDecimal.ZERO;
    private static final BigDecimal MAX_GRADE = new BigDecimal("10.0");

    private static final BigDecimal MIN_WEIGHT = BigDecimal.ONE;
    private static final BigDecimal MAX_WEIGHT = new BigDecimal("10.0");

    private final BigDecimal value;
    private final BigDecimal weight;

    public Activity(BigDecimal value, BigDecimal weight) {
        if (value == null
                || value.compareTo(MIN_GRADE) < 0
                || value.compareTo(MAX_GRADE) > 0) {
            throw new IllegalArgumentException("Activity value must be between 0.0 and 10.0");
        }

        if (weight == null
                || weight.compareTo(MIN_WEIGHT) < 0
                || weight.compareTo(MAX_WEIGHT) > 0) {
            throw new IllegalArgumentException("Activity weight must be between 1.0 and 10.0");
        }

        this.value = value;
        this.weight = weight;
    }

    public BigDecimal value() {
        return value;
    }

    public BigDecimal weight() {
        return weight;
    }
}
