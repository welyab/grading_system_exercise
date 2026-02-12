package dev.welyab.gradingsystem.correct.v3_multitask_exams;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public interface GradeCalculationPolicy {

    boolean supports(Grades grades);

    BigDecimal calculate(Grades grades);

    public static BigDecimal average(
            List<Grade> grades,
            int scale,
            RoundingMode roundingMode
    ) {
        BigDecimal sum = grades.stream()
                .map(g -> g.value(scale, roundingMode))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sum.divide(
                BigDecimal.valueOf(grades.size()),
                scale,
                roundingMode
        );
    }
}
