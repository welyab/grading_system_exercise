package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Result;

public class ApprovedWithFinalExamResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithFinalExamResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApprovedByGrade()
                && resultInformation.isApprovedByFrequency()
                && resultInformation.getGrades().finalExam().isPresent();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITH_FINAL_EXAM;
    }
}
