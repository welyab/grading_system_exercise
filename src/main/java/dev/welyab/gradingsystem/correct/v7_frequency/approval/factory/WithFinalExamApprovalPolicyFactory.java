package dev.welyab.gradingsystem.correct.v7_frequency.approval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.approval.WithFinalExamApprovalPolicy;

import java.math.BigDecimal;

public class WithFinalExamApprovalPolicyFactory implements ApprovalPolicyFactory {
    private static final WithFinalExamApprovalPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new WithFinalExamApprovalPolicy(new BigDecimal("6.0"));

    @Override
    public WithFinalExamApprovalPolicy getObject() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
