package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;


import java.util.List;
import java.util.ServiceLoader;
import java.util.stream.Collectors;

public class DefaultGradeCalculationPolicyResolver implements GradeCalculationPolicyResolver {

    private final List<GradeCalculationPolicy> policies;

    public DefaultGradeCalculationPolicyResolver() {
        policies = ServiceLoader
                .load(GradeCalculationPolicy.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public GradeCalculationPolicy resolve(Grades grades) {
        return policies
                .stream()
                .filter(p -> p.supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No GradeCalculationPolicy found for grades: " + grades
                                + ". Available policies: " + policies.stream()
                                .map(p -> p.getClass().getName())
                                .collect(Collectors.joining(", "))
                ));
    }
}
