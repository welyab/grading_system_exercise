package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory.RegularGradeCalculatorFactoryProvider;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
