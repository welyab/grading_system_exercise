package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ResultInformation;

public interface ResultEvaluatorPolicyFactoryProvider {
    ResultEvaluatorPolicyFactory get(ResultInformation resultInformation);
}
