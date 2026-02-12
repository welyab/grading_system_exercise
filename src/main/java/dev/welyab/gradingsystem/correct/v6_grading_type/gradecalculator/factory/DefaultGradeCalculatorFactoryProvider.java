package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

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
    public GradeCalculatorPolicyFactory get(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.get().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
