package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

public interface RegularGradeCalculatorFactoryProvider {
    RegularGradeCalculatorPolicyFactory get(Grades grades);
}
