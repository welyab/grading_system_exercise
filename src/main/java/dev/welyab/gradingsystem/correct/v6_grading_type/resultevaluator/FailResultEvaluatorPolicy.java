package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.Result;

import java.math.BigDecimal;

public class FailResultEvaluatorPolicy implements ResultEvaluatorPolicy {

    public FailResultEvaluatorPolicy(
    ) {
    }

    @Override
    public boolean supports(ResultInformation resultInformation) {
        return !resultInformation.isApproved();
    }

    @Override
    public Result execute(ResultInformation resultInformation) {
        return Result.FAIL;
    }
}
