package dev.welyab.gradingsystem.correct.v7_frequency.approval.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.approval.NonFinalExamApprovalPolicy;

import java.math.BigDecimal;

public class NonFinalExamApprovalPolicyFactory implements ApprovalPolicyFactory {
    private static final NonFinalExamApprovalPolicy NON_FINAL_EXAM_APPROVAL_POLICY = new NonFinalExamApprovalPolicy(new BigDecimal("7.0"));

    @Override
    public NonFinalExamApprovalPolicy getObject() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
