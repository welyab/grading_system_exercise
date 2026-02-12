package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;

import java.math.BigDecimal;

public class SimpleApprovalPolicy implements ApprovalPolicy {

    private final BigDecimal passingGrade;

    public SimpleApprovalPolicy(
            BigDecimal passingGrade
    ) {
        this.passingGrade = passingGrade;
    }

    @Override
    public boolean evaluate(BigDecimal finalGrade) {
        return finalGrade.compareTo(passingGrade) >= 0;
    }
}
