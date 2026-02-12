package dev.welyab.gradingsystem.correct.v6_grading_type;


import dev.welyab.gradingsystem.correct.v6_grading_type.approval.factory.ApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory.GradeCalculatorFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.ResultInformation;
import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory.ResultEvaluatorPolicyFactoryProvider;

import java.math.BigDecimal;

public class GradeEvaluationService {

    private final GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider;
    private final ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider;
    private final ResultEvaluatorPolicyFactoryProvider resultEvaluatorPolicyFactoryProvider;

    public GradeEvaluationService(
            GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider,
            ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider,
            ResultEvaluatorPolicyFactoryProvider resultEvaluatorPolicyFactoryProvider
    ) {
        this.gradeCalculatorFactoryProvider = gradeCalculatorFactoryProvider;
        this.approvalPolicyFactoryProvider = approvalPolicyFactoryProvider;
        this.resultEvaluatorPolicyFactoryProvider = resultEvaluatorPolicyFactoryProvider;
    }

    public Result evaluate(Grades grades) {
        BigDecimal finalGrade = gradeCalculatorFactoryProvider
                .get(grades)
                .get()
                .execute(grades);
        boolean approved = approvalPolicyFactoryProvider
                .get(grades)
                .get()
                .execute(finalGrade);
        ResultInformation resultInformation = new ResultInformation(
                approved,
                grades
        );
        return resultEvaluatorPolicyFactoryProvider
                .get(resultInformation)
                .get()
                .execute(resultInformation);
    }
}
