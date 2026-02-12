package dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;

public interface ApprovalPolicyFactoryProvider  {
    ApprovalPolicyFactory get(Grades grades);
}
