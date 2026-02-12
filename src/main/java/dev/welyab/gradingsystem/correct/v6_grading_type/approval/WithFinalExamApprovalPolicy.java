package dev.welyab.gradingsystem.correct.v6_grading_type.approval;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

import java.math.BigDecimal;

public class WithFinalExamApprovalPolicy implements ApprovalPolicy {

    private final BigDecimal passingGrade;

    public WithFinalExamApprovalPolicy(
            BigDecimal passingGrade
    ) {
        this.passingGrade = passingGrade;
    }

    @Override
    public boolean supports(Grades grades) {
        return grades.finalExam().isPresent();
    }

    @Override
    public Boolean execute(BigDecimal bigDecimal) {
        return bigDecimal.compareTo(passingGrade) >= 0;
    }
}
