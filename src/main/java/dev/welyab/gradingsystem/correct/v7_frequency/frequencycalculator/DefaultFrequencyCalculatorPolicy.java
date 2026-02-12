package dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DefaultFrequencyCalculatorPolicy implements FrequencyCalculatorPolicy {

    public DefaultFrequencyCalculatorPolicy(
    ) {
    }

    @Override
    public boolean supports(Grades grades) {
        return true;
    }

    @Override
    public BigDecimal execute(Grades grades) {
        return BigDecimal.valueOf(grades.classesAttendanceCount())
                .divide(BigDecimal.valueOf(grades.totalClasses()), 1, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100."))
                .setScale(1, RoundingMode.HALF_UP);
    }
}
