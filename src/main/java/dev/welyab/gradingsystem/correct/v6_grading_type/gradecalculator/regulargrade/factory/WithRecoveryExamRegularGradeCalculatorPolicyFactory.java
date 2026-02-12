package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.WithRecoveryExamRegularGradeCalculator;

public class WithRecoveryExamRegularGradeCalculatorPolicyFactory implements RegularGradeCalculatorPolicyFactory {
    private static final WithRecoveryExamRegularGradeCalculator NON_FINAL_EXAM_APPROVAL_POLICY = new WithRecoveryExamRegularGradeCalculator();

    @Override
    public WithRecoveryExamRegularGradeCalculator get() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
