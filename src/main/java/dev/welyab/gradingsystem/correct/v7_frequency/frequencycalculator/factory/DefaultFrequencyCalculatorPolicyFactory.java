package dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator.DefaultFrequencyCalculatorPolicy;

public class DefaultFrequencyCalculatorPolicyFactory implements FrequencyCalculatorPolicyFactory {
    private static final DefaultFrequencyCalculatorPolicy DEFAULT_FREQUENCY_CALCULATOR_POLICY = new DefaultFrequencyCalculatorPolicy();

    @Override
    public DefaultFrequencyCalculatorPolicy getObject() {
        return DEFAULT_FREQUENCY_CALCULATOR_POLICY;
    }
}
