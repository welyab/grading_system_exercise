package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator.regulargrade;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.strategy.Strategy;

import java.math.BigDecimal;

public interface RegularGradeCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
