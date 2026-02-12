package dev.welyab.gradingsystem.correct.v2_replacement_exam.v1;

import java.math.BigDecimal;
import java.util.List;

public class Usage {
    public static void main(String[] args) {
        Grades grades = new Grades(List.of(
                new Grade(new BigDecimal("8.0")),
                new Grade(new BigDecimal("6.5")),
                new Grade(new BigDecimal("7.0"))
        ));
        GradeCalculationPolicy gradeCalculationPolicy = new BestOfThreeWithRecoveryCalculation();
        ApprovalPolicy approvalPolicy = new SimpleApprovalPolicy(new BigDecimal("7.0"));
        GradeEvaluationService service = new GradeEvaluationService(
                gradeCalculationPolicy,
                approvalPolicy
        );
        boolean approved = service.evaluate(grades);
        System.out.printf("Approved: %b\n", approved);
    }
}
