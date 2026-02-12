package dev.welyab.gradingsystem.correct.v5_final_exam;

import dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory.ApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v5_final_exam.approval.factory.DefaultApprovalPolicyFactoryProvider;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory.DefaultGradeCalculatorFactoryProvider;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory.GradeCalculatorFactoryProvider;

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
                new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1")))),
                new Grade(List.of(new Task(new BigDecimal("6.0"), new BigDecimal("1"))))
        );
        GradeCalculatorFactoryProvider gradeCalculatorFactoryProvider = new DefaultGradeCalculatorFactoryProvider();
        ApprovalPolicyFactoryProvider approvalPolicyFactoryProvider = new DefaultApprovalPolicyFactoryProvider();
        GradeEvaluationService service = new GradeEvaluationService(
                gradeCalculatorFactoryProvider,
                approvalPolicyFactoryProvider
        );
        boolean approved = service.evaluate(grades);
        System.out.printf("Approved: %b\n", approved);
    }
}
