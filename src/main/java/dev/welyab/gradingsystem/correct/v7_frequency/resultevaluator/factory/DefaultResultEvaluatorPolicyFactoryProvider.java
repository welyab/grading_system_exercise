package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ResultInformation;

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
    public ResultEvaluatorPolicyFactory getFactory(ResultInformation resultInformation) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.getObject().supports(resultInformation))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + resultInformation));
    }
}
