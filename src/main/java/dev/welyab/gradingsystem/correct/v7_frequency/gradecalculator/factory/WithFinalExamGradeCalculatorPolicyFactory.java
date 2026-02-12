package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.WithFinalExamGradeCalculator;
import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithFinalExamGradeCalculator NON_FINAL_EXAM_APPROVAL_POLICY =
            new WithFinalExamGradeCalculator(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithFinalExamGradeCalculator getObject() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
