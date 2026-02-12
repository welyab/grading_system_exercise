package dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.approval.WithFinalExamApprovalPolicy;

import java.math.BigDecimal;

public class WithFinalExamApprovalPolicyFactory implements ApprovalPolicyFactory {
    private static final WithFinalExamApprovalPolicy WITH_FINAL_EXAM_APPROVAL_POLICY = new WithFinalExamApprovalPolicy(new BigDecimal("6.0"));

    @Override
    public WithFinalExamApprovalPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
