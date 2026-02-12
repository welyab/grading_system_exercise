package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ApprovedWithFinalExamResultEvaluatorPolicy;

public class ApprovedWithFinalExamResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithFinalExamResultEvaluatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithFinalExamResultEvaluatorPolicy();

    @Override
    public ApprovedWithFinalExamResultEvaluatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
