package dev.welyab.gradingsystem.correct.v3_multitask_exams;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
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
                .sorted(Comparator.comparing(g -> g.value(SCALE, ROUNDING_MODE)))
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
