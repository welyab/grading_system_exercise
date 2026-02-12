package dev.welyab.gradingsystem.correct.v5_final_exam;


import dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory.ApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory.GradeCalculatorFactoryProvider;

import java.math.BigDecimal;

public class GradeEvaluationService {

    private final GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider;
    private final ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider;

    public GradeEvaluationService(
            GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider,
            ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider
    ) {
        this.gradeCalculatorFactoryProvider = gradeCalculatorFactoryProvider;
        this.approvalPolicyFactoryProvider = approvalPolicyFactoryProvider;
    }

    public boolean evaluate(Grades grades) {
        BigDecimal finalGrade = gradeCalculatorFactoryProvider
                .get(grades)
                .get()
                .execute(grades);
        return approvalPolicyFactoryProvider
                .get(grades)
                .get()
                .execute(finalGrade);
    }
}
