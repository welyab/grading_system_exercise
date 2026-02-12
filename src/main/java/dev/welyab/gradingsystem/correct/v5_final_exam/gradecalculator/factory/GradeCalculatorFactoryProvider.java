package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.factory;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;

public interface GradeCalculatorFactoryProvider {
    GradeCalculatorPolicyFactory get(Grades grades);
}
