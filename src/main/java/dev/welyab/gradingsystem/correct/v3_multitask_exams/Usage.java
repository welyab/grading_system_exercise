package dev.welyab.gradingsystem.correct.v3_multitask_exams;

import java.math.BigDecimal;
import java.util.List;

public class Usage {
    public static void main(String[] args) {
        Grades grades = new Grades(
                List.of(
                        new Grade(List.of(new Activity(new BigDecimal("8.0")))),
                        new Grade(List.of(new Activity(new BigDecimal("6.5")))),
                        new Grade(List.of(new Activity(new BigDecimal("1.0"))))
                ),
                new Grade(List.of(new Activity(new BigDecimal("10.0"))))
        );
        GradeCalculationPolicyResolver defaultGradeCalculationPolicyResolver = new DefaultGradeCalculationPolicyResolver();
        ApprovalPolicy approvalPolicy = new SimpleApprovalPolicy(new BigDecimal("7.0"));
        GradeEvaluationService service = new GradeEvaluationService(
                defaultGradeCalculationPolicyResolver,
                approvalPolicy
        );
        boolean approved = service.evaluate(grades);
        System.out.printf("Approved: %b\n", approved);
    }
}
