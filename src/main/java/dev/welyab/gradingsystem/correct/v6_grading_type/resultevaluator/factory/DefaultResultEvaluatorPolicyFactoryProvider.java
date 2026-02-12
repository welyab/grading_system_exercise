package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ResultInformation;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultResultEvaluatorPolicyFactoryProvider implements ResultEvaluatorPolicyFactoryProvider {

    private final List<ResultEvaluatorPolicyFactory> approvalPolicyFactories;

    public DefaultResultEvaluatorPolicyFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(ResultEvaluatorPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public ResultEvaluatorPolicyFactory get(ResultInformation resultInformation) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.get().supports(resultInformation))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + resultInformation));
    }
}
