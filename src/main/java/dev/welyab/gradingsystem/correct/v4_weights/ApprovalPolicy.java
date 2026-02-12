package dev.welyab.gradingsystem.correct.v4_weights;

import java.math.BigDecimal;

public interface ApprovalPolicy {

    boolean evaluate(BigDecimal finalGrade);
}
