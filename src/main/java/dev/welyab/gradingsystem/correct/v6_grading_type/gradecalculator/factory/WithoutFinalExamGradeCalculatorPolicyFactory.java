package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.WithoutFinalExamGradeCalculatorPolicy;
import dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithoutFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithoutFinalExamGradeCalculatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY =
            new WithoutFinalExamGradeCalculatorPolicy(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithoutFinalExamGradeCalculatorPolicy get() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
