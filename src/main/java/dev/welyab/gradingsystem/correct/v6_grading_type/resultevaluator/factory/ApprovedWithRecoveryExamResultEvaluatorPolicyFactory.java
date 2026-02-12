package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ApprovedWithRecoveryExamResultEvaluatorPolicy;

public class ApprovedWithRecoveryExamResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithRecoveryExamResultEvaluatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithRecoveryExamResultEvaluatorPolicy();

    @Override
    public ApprovedWithRecoveryExamResultEvaluatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
