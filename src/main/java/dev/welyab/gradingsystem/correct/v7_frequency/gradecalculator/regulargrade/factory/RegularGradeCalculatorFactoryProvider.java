package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public interface RegularGradeCalculatorFactoryProvider {
    RegularGradeCalculatorPolicyFactory get(Grades grades);
}
