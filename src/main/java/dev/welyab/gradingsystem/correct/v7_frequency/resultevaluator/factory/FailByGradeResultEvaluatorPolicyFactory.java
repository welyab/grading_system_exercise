package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.FailByFrequencyResultEvaluatorPolicy;
import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.FailByGradeResultEvaluatorPolicy;

public class FailByGradeResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final FailByGradeResultEvaluatorPolicy FAIL_BY_GRADE_RESULT_EVALUATOR_POLICY = new FailByGradeResultEvaluatorPolicy();

    @Override
    public FailByGradeResultEvaluatorPolicy getObject() {
        return FAIL_BY_GRADE_RESULT_EVALUATOR_POLICY;
    }
}
