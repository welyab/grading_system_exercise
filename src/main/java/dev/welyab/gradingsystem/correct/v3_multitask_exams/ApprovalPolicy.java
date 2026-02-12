package dev.welyab.gradingsystem.correct.v3_multitask_exams;

import java.math.BigDecimal;

public interface ApprovalPolicy {

    boolean evaluate(BigDecimal finalGrade);
}
