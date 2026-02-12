package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.WithoutFinalExamGradeCalculatorPolicy;
import dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithoutFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithoutFinalExamGradeCalculatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY =
            new WithoutFinalExamGradeCalculatorPolicy(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithoutFinalExamGradeCalculatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
