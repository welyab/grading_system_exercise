package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Result;

public class FailByFrequencyResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public FailByFrequencyResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApprovedByGrade()
                && !resultInformation.isApprovedByFrequency();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.FAIL_BY_FREQUENCY;
    }
}
