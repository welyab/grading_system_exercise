package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public interface GradeCalculatorFactoryProvider {
    GradeCalculatorPolicyFactory getFactory(Grades grades);
}
