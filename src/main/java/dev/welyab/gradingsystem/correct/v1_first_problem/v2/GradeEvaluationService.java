package dev.welyab.gradingsystem.correct.v1_first_problem.v2;


import java.math.BigDecimal;

public class GradeEvaluationService {

    private final GradeCalculationPolicy calculationPolicy;
    private final ApprovalPolicy approvalPolicy;

    public GradeEvaluationService(
            GradeCalculationPolicy calculationPolicy,
            ApprovalPolicy approvalPolicy
    ) {
        this.calculationPolicy = calculationPolicy;
        this.approvalPolicy = approvalPolicy;
    }

    public boolean evaluate(Grades grades) {
        BigDecimal finalGrade = calculationPolicy.calculate(grades);
        return approvalPolicy.evaluate(finalGrade);
    }
}
