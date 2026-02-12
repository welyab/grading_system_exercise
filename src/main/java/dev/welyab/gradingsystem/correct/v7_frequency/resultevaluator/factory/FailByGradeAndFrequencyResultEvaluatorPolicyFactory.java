package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.FailByGradeAndFrequencyResultEvaluatorPolicy;
import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.FailByGradeResultEvaluatorPolicy;

public class FailByGradeAndFrequencyResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final FailByGradeAndFrequencyResultEvaluatorPolicy FAIL_BY_GRADE_RESULT_EVALUATOR_POLICY = new FailByGradeAndFrequencyResultEvaluatorPolicy();

    @Override
    public FailByGradeAndFrequencyResultEvaluatorPolicy getObject() {
        return FAIL_BY_GRADE_RESULT_EVALUATOR_POLICY;
    }
}
