package dev.welyab.gradingsystem.correct.v1_first_problem.v2;


import java.math.BigDecimal;
import java.math.RoundingMode;

public class SimpleAverageCalculation implements GradeCalculationPolicy {

    private static final int SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    @Override
    public BigDecimal calculate(Grades grades) {
        BigDecimal sum = grades
                .exams()
                .stream()
                .map(Grade::value)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sum.divide(
                BigDecimal.valueOf(grades.exams().size()),
                SCALE,
                ROUNDING_MODE
        );
    }
}
