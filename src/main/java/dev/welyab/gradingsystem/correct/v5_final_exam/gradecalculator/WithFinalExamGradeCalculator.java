package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory.RegularGradeCalculatorFactoryProvider;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.stream.Stream;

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
                .get()
                .execute(grades)
                .add(grades.finalExam().get().value(1, RoundingMode.HALF_UP))
                .divide(new BigDecimal("2.0"), 1, RoundingMode.HALF_UP);
    }
}
