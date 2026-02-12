package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;


import java.math.BigDecimal;
import java.math.RoundingMode;

public class SimpleAverageCalculation implements GradeCalculationPolicy {

    private static final int SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    @Override
    public boolean supports(Grades grades) {
        return grades.recoveryExam().isEmpty();
    }

    @Override
    public BigDecimal calculate(Grades grades) {
        return GradeCalculationPolicy.average(
                grades.regularExams(),
                SCALE,
                ROUNDING_MODE
        );
    }
}
