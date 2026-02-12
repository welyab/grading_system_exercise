package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultRegularGradeCalculatorFactoryProvider implements RegularGradeCalculatorFactoryProvider {

    private final List<RegularGradeCalculatorPolicyFactory> approvalPolicyFactories;

    public DefaultRegularGradeCalculatorFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(RegularGradeCalculatorPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public RegularGradeCalculatorPolicyFactory get(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.getObject().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
