package dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval.DefaultFrequencyApprovalPolicy;

import java.math.BigDecimal;

public class DefaultFrequencyApprovalPolicyFactory implements FrequencyApprovalPolicyFactory {
    private static final DefaultFrequencyApprovalPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new DefaultFrequencyApprovalPolicy(new BigDecimal("75.0"));

    @Override
    public DefaultFrequencyApprovalPolicy getObject() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
