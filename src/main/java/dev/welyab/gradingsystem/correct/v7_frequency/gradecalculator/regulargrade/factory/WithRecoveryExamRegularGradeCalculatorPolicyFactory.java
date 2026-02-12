package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.WithRecoveryExamRegularGradeCalculator;

public class WithRecoveryExamRegularGradeCalculatorPolicyFactory implements RegularGradeCalculatorPolicyFactory {
    private static final WithRecoveryExamRegularGradeCalculator NON_FINAL_EXAM_APPROVAL_POLICY = new WithRecoveryExamRegularGradeCalculator();

    @Override
    public WithRecoveryExamRegularGradeCalculator getObject() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
