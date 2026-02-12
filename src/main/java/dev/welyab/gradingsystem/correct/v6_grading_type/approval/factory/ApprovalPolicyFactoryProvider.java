package dev.welyab.gradingsystem.correct.v6_grading_type.approval.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

public interface ApprovalPolicyFactoryProvider  {
    ApprovalPolicyFactory get(Grades grades);
}
