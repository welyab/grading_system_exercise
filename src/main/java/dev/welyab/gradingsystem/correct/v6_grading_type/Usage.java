package dev.welyab.gradingsystem.correct.v6_grading_type;

import dev.welyab.gradingsystem.correct.v6_grading_type.approval.factory.ApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.approval.factory.DefaultApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory.DefaultGradeCalculatorFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory.GradeCalculatorFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory.DefaultResultEvaluatorPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator.factory.ResultEvaluatorPolicyFactoryProvider;

import java.math.BigDecimal;
import java.util.List;

public class Usage {
    public static void main(String[] args) {
        Grades grades = new Grades(
                List.of(
                        new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1")))),
                        new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1")))),
                        new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1"))))
                ),
                new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1"))))
        );
        GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider = new DefaultGradeCalculatorFactoryProvider();
        ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider = new DefaultApprovalPolicyFactoryProvider();
        ResultEvaluatorPolicyFactoryProvider resultEvaluatorPolicyFactoryProvider = new DefaultResultEvaluatorPolicyFactoryProvider();
        GradeEvaluationService service = new GradeEvaluationService(
                gradeCalculatorFactoryProvider,
                approvalPolicyFactoryProvider,
                resultEvaluatorPolicyFactoryProvider
        );
        Result result = service.evaluate(grades);
        System.out.printf("Approved: %s\n", result);
    }
}
