package dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultFrequencyApprovalPolicyFactoryProvider implements FrequencyApprovalPolicyFactoryProvider {

    private final List<FrequencyApprovalPolicyFactory> approvalPolicyFactories;

    public DefaultFrequencyApprovalPolicyFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(FrequencyApprovalPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public FrequencyApprovalPolicyFactory getFactory(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.getObject().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
