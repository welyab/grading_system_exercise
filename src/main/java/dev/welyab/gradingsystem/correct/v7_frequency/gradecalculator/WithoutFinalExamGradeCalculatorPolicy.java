package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory.RegularGradeCalculatorFactoryProvider;

import java.math.BigDecimal;

public class WithoutFinalExamGradeCalculatorPolicy implements GradeCalculatorPolicy {

    private final RegularGradeCalculatorFactoryProvider regularGradeCalculatorFactoryProvider;

    public WithoutFinalExamGradeCalculatorPolicy(
            RegularGradeCalculatorFactoryProvider regularGradeCalculatorFactoryProvider
    ) {
        this.regularGradeCalculatorFactoryProvider = regularGradeCalculatorFactoryProvider;
    }

    @Override
    public boolean supports(Grades grades) {
        return grades.finalExam().isEmpty();
    }

    @Override
    public BigDecimal execute(Grades grades) {
        return regularGradeCalculatorFactoryProvider
                .get(grades)
                .getObject()
                .execute(grades);
    }
}
