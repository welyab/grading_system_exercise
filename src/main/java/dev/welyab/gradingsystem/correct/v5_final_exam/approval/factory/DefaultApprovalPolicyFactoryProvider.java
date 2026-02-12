package dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.approval.ApprovalPolicy;
import dev.welyab.gradingsystem.correct.v5_final_exam.strategy.Strategy;

import java.util.List;
import java.util.ServiceLoader;

public class DefaultApprovalPolicyFactoryProvider implements ApprovalPolicyFactoryProvider {

    private final List<ApprovalPolicyFactory> approvalPolicyFactories;

    public DefaultApprovalPolicyFactoryProvider() {
        approvalPolicyFactories = ServiceLoader
                .load(ApprovalPolicyFactory.class)
                .stream()
                .map(ServiceLoader.Provider::get)
                .toList();
    }

    @Override
    public ApprovalPolicyFactory get(Grades grades) {
        return approvalPolicyFactories
                .stream()
                .filter(f -> f.get().supports(grades))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No approval policy factory found for the grades " + grades));
    }
}
