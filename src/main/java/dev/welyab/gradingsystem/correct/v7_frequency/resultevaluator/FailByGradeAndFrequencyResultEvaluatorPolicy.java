package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Result;

public class FailByGradeAndFrequencyResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public FailByGradeAndFrequencyResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return !resultInformation.isApprovedByGrade()
                && !resultInformation.isApprovedByFrequency();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.FAIL_BY_FREQUENCY_AND_GRADE;
    }
}
