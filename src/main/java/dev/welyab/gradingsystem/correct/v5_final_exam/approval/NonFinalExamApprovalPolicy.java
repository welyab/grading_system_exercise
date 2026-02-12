package dev.welyab.gradingsystem.correct.v5_final_exam.approval;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;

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
