package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.WithoutRecoveryExamRegularGradeCalculatorPolicy;

import java.math.BigDecimal;

public class WithoutRecoveryExamRegularGradeCalculatorPolicyFactory implements RegularGradeCalculatorPolicyFactory {
    private static final WithoutRecoveryExamRegularGradeCalculatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new WithoutRecoveryExamRegularGradeCalculatorPolicy(new BigDecimal("6.0"));

    @Override
    public WithoutRecoveryExamRegularGradeCalculatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
