package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ResultInformation;

public interface ResultEvaluatorPolicyFactoryProvider {
    ResultEvaluatorPolicyFactory getFactory(ResultInformation resultInformation);
}
