package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.WithFinalExamGradeCalculator;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithFinalExamGradeCalculator NON_FINAL_EXAM_APPROVAL_POLICY =
            new WithFinalExamGradeCalculator(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithFinalExamGradeCalculator get() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
