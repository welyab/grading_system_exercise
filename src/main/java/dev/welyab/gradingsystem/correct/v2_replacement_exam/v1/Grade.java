package dev.welyab.gradingsystem.correct.v2_replacement_exam.v1;

import java.math.BigDecimal;

public final class Grade {

    private static final BigDecimal MIN = BigDecimal.ZERO;
    private static final BigDecimal MAX = new BigDecimal("10.0");

    private final BigDecimal value;

    public Grade(BigDecimal value) {
        if (value == null
                || value.compareTo(MIN) < 0
                || value.compareTo(MAX) > 0
        ) {
            throw new IllegalArgumentException("Grade must be between 0.0 and 10.0");
        }
        this.value = value;
    }

    public BigDecimal value() {
        return value;
    }
}
