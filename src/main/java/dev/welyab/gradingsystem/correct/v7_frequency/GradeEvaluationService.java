package dev.welyab.gradingsystem.correct.v7_frequency;


import dev.welyab.gradingsystem.correct.v7_frequency.approval.factory.ApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval.factory.FrequencyApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator.factory.FrequencyCalculatorPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.factory.GradeCalculatorFactoryProvider;
import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.ResultInformation;
import dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator.factory.ResultEvaluatorPolicyFactoryProvider;

import java.math.BigDecimal;

public class GradeEvaluationService {

    private final GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider;
    private final ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider;
    private final ResultEvaluatorPolicyFactoryProvider resultEvaluatorPolicyFactoryProvider;
    private final FrequencyCalculatorPolicyFactoryProvider frequencyCalculatorPolicyFactoryProvider;
    private final FrequencyApprovalPolicyFactoryProvider frequencyApprovalPolicyFactoryProvider;

    public GradeEvaluationService(
            GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider,
            ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider,
            ResultEvaluatorPolicyFactoryProvider resultEvaluatorPolicyFactoryProvider,
            FrequencyCalculatorPolicyFactoryProvider frequencyCalculatorPolicyFactoryProvider,
            FrequencyApprovalPolicyFactoryProvider frequencyApprovalPolicyFactoryProvider
    ) {
        this.gradeCalculatorFactoryProvider = gradeCalculatorFactoryProvider;
        this.approvalPolicyFactoryProvider = approvalPolicyFactoryProvider;
        this.resultEvaluatorPolicyFactoryProvider = resultEvaluatorPolicyFactoryProvider;
        this.frequencyCalculatorPolicyFactoryProvider = frequencyCalculatorPolicyFactoryProvider;
        this.frequencyApprovalPolicyFactoryProvider = frequencyApprovalPolicyFactoryProvider;
    }

    public Result evaluate(Grades grades) {
        BigDecimal finalGrade = gradeCalculatorFactoryProvider
                .getFactory(grades)
                .getObject()
                .execute(grades);
        boolean approvedByGrade = approvalPolicyFactoryProvider
                .getFactory(grades)
                .getObject()
                .execute(finalGrade);
        BigDecimal frequency = frequencyCalculatorPolicyFactoryProvider
                .getFactory(grades)
                .getObject()
                .execute(grades);
        boolean approvedByFrequency = frequencyApprovalPolicyFactoryProvider
                .getFactory(grades)
                .getObject()
                .execute(frequency);
        ResultInformation resultInformation = new ResultInformation(
                approvedByGrade,
                approvedByFrequency,
                grades
        );
        return resultEvaluatorPolicyFactoryProvider
                .getFactory(resultInformation)
                .getObject()
                .execute(resultInformation);
    }
}
