package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ApprovedWithoutExtraExamsResultEvaluatorPolicy;

public class ApprovedWithoutExtraExamsResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithoutExtraExamsResultEvaluatorPolicy NON_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithoutExtraExamsResultEvaluatorPolicy();

    @Override
    public ApprovedWithoutExtraExamsResultEvaluatorPolicy get() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
