package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ApprovedWithFinalExamResultEvaluatorPolicy;

public class ApprovedWithFinalExamResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithFinalExamResultEvaluatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithFinalExamResultEvaluatorPolicy();

    @Override
    public ApprovedWithFinalExamResultEvaluatorPolicy getObject() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
