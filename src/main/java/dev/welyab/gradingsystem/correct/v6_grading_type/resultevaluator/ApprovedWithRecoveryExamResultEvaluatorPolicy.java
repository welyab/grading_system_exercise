package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.Result;

import java.math.BigDecimal;

public class ApprovedWithRecoveryExamResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithRecoveryExamResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApproved()
                && resultInformation.getGrades().recoveryExam().isPresent()
                && resultInformation.getGrades().finalExam().isEmpty();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITH_RECOVERY_EXAM;
    }
}
