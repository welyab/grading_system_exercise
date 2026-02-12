package dev.welyab.gradingsystem.correct.v2_replacement_exam.v2;


import java.math.BigDecimal;

public class GradeEvaluationService {

    private final GradeCalculationPolicyResolver gradeCalculationPolicyResolver;
    private final ApprovalPolicy approvalPolicy;

    public GradeEvaluationService(
            GradeCalculationPolicyResolver gradeCalculationPolicyResolver,
            ApprovalPolicy approvalPolicy
    ) {
        this.gradeCalculationPolicyResolver = gradeCalculationPolicyResolver;
        this.approvalPolicy = approvalPolicy;
    }

    public boolean evaluate(Grades grades) {
        BigDecimal finalGrade = gradeCalculationPolicyResolver
                .resolve(grades)
                .calculate(grades);
        return approvalPolicy.evaluate(finalGrade);
    }
}
