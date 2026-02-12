package dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultFrequencyCalculatorPolicyFactoryProvider implements FrequencyCalculatorPolicyFactoryProvider {

    private final List<FrequencyCalculatorPolicyFactory> approvalPolicyFactories;

    public DefaultFrequencyCalculatorPolicyFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(FrequencyCalculatorPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public FrequencyCalculatorPolicyFactory getFactory(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.getObject().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
