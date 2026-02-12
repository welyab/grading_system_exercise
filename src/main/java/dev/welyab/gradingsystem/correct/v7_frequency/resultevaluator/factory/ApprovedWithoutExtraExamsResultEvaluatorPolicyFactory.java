package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ApprovedWithoutExtraExamsResultEvaluatorPolicy;

public class ApprovedWithoutExtraExamsResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final ApprovedWithoutExtraExamsResultEvaluatorPolicy NON_FINAL_EXAM_APPROVAL_POLICY = new ApprovedWithoutExtraExamsResultEvaluatorPolicy();

    @Override
    public ApprovedWithoutExtraExamsResultEvaluatorPolicy getObject() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
