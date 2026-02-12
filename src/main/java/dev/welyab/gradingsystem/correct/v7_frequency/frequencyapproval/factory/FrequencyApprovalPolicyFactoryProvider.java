package dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public interface FrequencyApprovalPolicyFactoryProvider {
    FrequencyApprovalPolicyFactory getFactory(Grades grades);
}
