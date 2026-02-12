package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.WithoutFinalExamGradeCalculatorPolicy;
import dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory.DefaultRegularGradeCalculatorFactoryProvider;

public class WithoutFinalExamGradeCalculatorPolicyFactory implements GradeCalculatorPolicyFactory {
    private static final WithoutFinalExamGradeCalculatorPolicy WITH_FINAL_EXAM_APPROVAL_POLICY =
            new WithoutFinalExamGradeCalculatorPolicy(new DefaultRegularGradeCalculatorFactoryProvider());

    @Override
    public WithoutFinalExamGradeCalculatorPolicy getObject() {
        return WITH_FINAL_EXAM_APPROVAL_POLICY;
    }
}
