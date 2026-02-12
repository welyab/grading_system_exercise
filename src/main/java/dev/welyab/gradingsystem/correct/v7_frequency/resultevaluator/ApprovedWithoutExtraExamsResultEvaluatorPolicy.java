package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Result;

public class ApprovedWithoutExtraExamsResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithoutExtraExamsResultEvaluatorPolicy(
    ) {
    }


    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApprovedByGrade()
                && resultInformation.isApprovedByFrequency()
                && resultInformation.getGrades().recoveryExam().isEmpty()
                && resultInformation.getGrades().finalExam().isEmpty();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITHOUT_EXTRA_EXAMS;
    }
}
