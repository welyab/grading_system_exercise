package dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.approval.NonFinalExamApprovalPolicy;

import java.math.BigDecimal;

public class NonFinalExamApprovalPolicyFactory implements ApprovalPolicyFactory {
    private static final NonFinalExamApprovalPolicy NON_FINAL_EXAM_APPROVAL_POLICY = new NonFinalExamApprovalPolicy(new BigDecimal("7.0"));

    @Override
    public NonFinalExamApprovalPolicy get() {
        return NON_FINAL_EXAM_APPROVAL_POLICY;
    }
}
