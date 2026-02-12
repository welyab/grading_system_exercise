package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class WithoutRecoveryExamRegularGradeCalculatorPolicy implements RegularGradeCalculatorPolicy {

    private final BigDecimal passingGrade;

    public WithoutRecoveryExamRegularGradeCalculatorPolicy(
            BigDecimal passingGrade
    ) {
        this.passingGrade = passingGrade;
    }

    @Override
    public boolean supports(Grades grades) {
        return grades.recoveryExam().isEmpty();
    }

    @Override
    public BigDecimal execute(Grades grades) {
        return grades
                .regularExams()
                .stream()
                .map(g -> g.value(1, RoundingMode.HALF_UP))
                .reduce(BigDecimal::add)
                .get()
                .divide(new BigDecimal("3.0"), 1, RoundingMode.HALF_UP);
    }
}
