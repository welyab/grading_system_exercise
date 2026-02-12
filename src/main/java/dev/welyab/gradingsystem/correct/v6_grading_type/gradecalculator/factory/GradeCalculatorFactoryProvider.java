package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

public interface GradeCalculatorFactoryProvider {
    GradeCalculatorPolicyFactory get(Grades grades);
}
