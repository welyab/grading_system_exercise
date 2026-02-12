package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory.RegularGradeCalculatorFactoryProvider;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class WithFinalExamGradeCalculator implements GradeCalculatorPolicy {

    private final RegularGradeCalculatorFactoryProvider regularGradeCalculatorFactoryProvider;

    public WithFinalExamGradeCalculator(
            RegularGradeCalculatorFactoryProvider regularGradeCalculatorFactoryProvider
    ) {
        this.regularGradeCalculatorFactoryProvider = regularGradeCalculatorFactoryProvider;
    }

    @Override
    public boolean supports(Grades grades) {
        return grades.finalExam().isPresent();
    }

    @Override
    public BigDecimal execute(Grades grades) {
        return regularGradeCalculatorFactoryProvider
                .get(grades)
                .getObject()
                .execute(grades)
                .add(grades.finalExam().get().value(1, RoundingMode.HALF_UP))
                .divide(new BigDecimal("2.0"), 1, RoundingMode.HALF_UP);
    }
}
