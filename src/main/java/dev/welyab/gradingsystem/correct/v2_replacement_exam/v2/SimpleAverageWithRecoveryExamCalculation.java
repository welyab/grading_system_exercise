package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Stream;

public class SimpleAverageWithRecoveryExamCalculation implements GradeCalculationPolicy {

    private static final int SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    @Override
    public boolean supports(Grades grades) {
        return grades.recoveryExam().isPresent();
    }

    @Override
    public BigDecimal calculate(Grades grades) {
        List<Grade> withoutMinimumGrade = grades
                .recoveryExam()
                .stream()
                .sorted((g1, g2) -> g1.value().compareTo(g2.value()))
                .skip(1)
                .toList();
        List<Grade> withRecoveryGrade = Stream.concat(
                withoutMinimumGrade.stream(),
                Stream.of(grades.recoveryExam().get())
        ).toList();
        return GradeCalculationPolicy.average(
                withRecoveryGrade,
                SCALE,
                ROUNDING_MODE
        );
    }
}
