package dev.welyab.gradingsystem.correct.v6_grading_type.approval.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.approval.WithFinalExamApprovalPolicy;

import java.math.BigDecimal;

public class WithFinalExamApprovalPolicyFactory implements ApprovalPolicyFactory {
    private static final WithFinalExamApprovalPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new WithFinalExamApprovalPolicy(new BigDecimal("6.0"));

    @Override
    public WithFinalExamApprovalPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
