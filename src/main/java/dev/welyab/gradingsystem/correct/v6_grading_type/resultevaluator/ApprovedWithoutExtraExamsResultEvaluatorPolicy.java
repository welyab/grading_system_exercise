package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.Result;

import java.math.BigDecimal;

public class ApprovedWithoutExtraExamsResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public ApprovedWithoutExtraExamsResultEvaluatorPolicy(
    ) {
    }


    @Override
    public boolean supports(ResultInformation resultInformation) {
        return resultInformation.isApproved()
                && resultInformation.getGrades().recoveryExam().isEmpty()
                && resultInformation.getGrades().finalExam().isEmpty();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.APPROVED_WITHOUT_EXTRA_EXAMS;
    }
}
