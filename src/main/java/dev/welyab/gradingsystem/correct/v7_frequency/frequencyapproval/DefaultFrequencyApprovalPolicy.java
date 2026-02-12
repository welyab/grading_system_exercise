package dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.math.BigDecimal;

public class DefaultFrequencyApprovalPolicy implements FrequencyApprovalPolicy {

    private final BigDecimal passingFrequency;

    public DefaultFrequencyApprovalPolicy(
            BigDecimal passingFrequency
    ) {
        this.passingFrequency = passingFrequency;
    }

    @Override
    public boolean supports(Grades grades) {
        return true;
    }

    @Override
    public Boolean execute(BigDecimal frequency) {
        return frequency.compareTo(passingFrequency) >= 0;
    }
}
