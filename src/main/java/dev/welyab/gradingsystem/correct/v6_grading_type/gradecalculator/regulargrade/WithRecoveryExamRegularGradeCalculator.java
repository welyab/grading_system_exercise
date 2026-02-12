package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.stream.Stream;

public class WithRecoveryExamRegularGradeCalculator implements RegularGradeCalculatorPolicy {

    @Override
    public boolean supports(Grades grades) {
        return grades.recoveryExam().isPresent();
    }

    @Override
    public BigDecimal execute(Grades grades) {
        return Stream.concat(
                        grades.regularExams().stream(),
                        Stream.of(grades.recoveryExam().get())
                ).map(g -> g.value(1, RoundingMode.HALF_UP))
                .sorted()
                .skip(1)
                .reduce(BigDecimal::add)
                .get()
                .divide(new BigDecimal("3.0"), 1, RoundingMode.HALF_UP);
    }
}
