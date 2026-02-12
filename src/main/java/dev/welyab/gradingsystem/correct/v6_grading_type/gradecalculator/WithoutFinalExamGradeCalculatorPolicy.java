package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.factory.RegularGradeCalculatorFactoryProvider;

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
                .get()
                .execute(grades);
    }
}
