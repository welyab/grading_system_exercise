package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;

import java.math.BigDecimal;

public interface ApprovalPolicy {

    boolean evaluate(BigDecimal finalGrade);
}
