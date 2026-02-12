package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.FailResultEvaluatorPolicy;

public class FailResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final FailResultEvaluatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new FailResultEvaluatorPolicy();

    @Override
    public FailResultEvaluatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
