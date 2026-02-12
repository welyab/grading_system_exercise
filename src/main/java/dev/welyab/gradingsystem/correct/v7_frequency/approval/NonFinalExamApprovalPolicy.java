package dev.welyab.gradingsystem.correct.v7_frequency.approval;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

import java.math.BigDecimal;

public class NonFinalExamApprovalPolicy implements ApprovalPolicy {

    private final BigDecimal passingGrade;

    public NonFinalExamApprovalPolicy(
            BigDecimal passingGrade
    ) {
        this.passingGrade = passingGrade;
    }

    @Override
    public boolean supports(Grades grades) {
        return grades.finalExam().isEmpty();
    }

    @Override
    public Boolean execute(BigDecimal bigDecimal) {
        return bigDecimal.compareTo(passingGrade) >= 0;
    }
}
