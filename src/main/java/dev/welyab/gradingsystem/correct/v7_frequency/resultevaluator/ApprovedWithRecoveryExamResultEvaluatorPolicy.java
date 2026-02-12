package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Result;

public class ApprovedWithRecoveryExamResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithRecoveryExamResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApprovedByGrade()
                && resultInformation.isApprovedByFrequency()
                && resultInformation.getGrades().recoveryExam().isPresent()
                && resultInformation.getGrades().finalExam().isEmpty();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITH_RECOVERY_EXAM;
    }
}
