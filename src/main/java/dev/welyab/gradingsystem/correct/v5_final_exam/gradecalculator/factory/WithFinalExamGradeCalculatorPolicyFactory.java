package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.WithFinalExamGradeCalculator;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithFinalExamGradeCalculator NON_FINAL_EXAM_APPROVAL_POLICY =
            new WithFinalExamGradeCalculator(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithFinalExamGradeCalculator get() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
