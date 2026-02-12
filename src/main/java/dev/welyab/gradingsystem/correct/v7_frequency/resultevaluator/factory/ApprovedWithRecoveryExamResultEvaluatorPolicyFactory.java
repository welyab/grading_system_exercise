package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ApprovedWithRecoveryExamResultEvaluatorPolicy;

public class ApprovedWithRecoveryExamResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithRecoveryExamResultEvaluatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithRecoveryExamResultEvaluatorPolicy();

    @Override
    public ApprovedWithRecoveryExamResultEvaluatorPolicy getObject() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
