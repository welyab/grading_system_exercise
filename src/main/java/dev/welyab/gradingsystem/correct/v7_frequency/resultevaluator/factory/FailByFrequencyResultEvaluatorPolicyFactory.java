package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.FailByFrequencyResultEvaluatorPolicy;

public class FailByFrequencyResultEvaluatorPolicyFactory implements ResultEvaluatorPolicyFactory {
    private static final FailByFrequencyResultEvaluatorPolicy FAIL_BY_FREQUENCY_RESULT_EVALUATOR_POLICY = new FailByFrequencyResultEvaluatorPolicy();

    @Override
    public FailByFrequencyResultEvaluatorPolicy getObject() {
        return FAIL_BY_FREQUENCY_RESULT_EVALUATOR_POLICY;
    }
}
