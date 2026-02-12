package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultGradeCalculatorFactoryProvider implements GradeCalculatorFactoryProvider {

    private final List<GradeCalculatorPolicyFactory> approvalPolicyFactories;

    public DefaultGradeCalculatorFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(GradeCalculatorPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public GradeCalculatorPolicyFactory getFactory(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.getObject().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
