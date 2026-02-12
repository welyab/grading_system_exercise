package dev.welyab.gradingsystem.correct.v7_frequency.approval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public interface ApprovalPolicyFactoryProvider  {
    ApprovalPolicyFactory getFactory(Grades grades);
}
