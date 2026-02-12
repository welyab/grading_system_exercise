package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Result;

public class ApprovedWithFinalExamResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithFinalExamResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApproved()
                && resultInformation.getGrades().finalExam().isPresent();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITH_FINAL_EXAM;
    }
}
