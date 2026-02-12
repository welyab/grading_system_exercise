package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;

public interface RegularGradeCalculatorFactoryProvider {
    RegularGradeCalculatorPolicyFactory get(Grades grades);
}
