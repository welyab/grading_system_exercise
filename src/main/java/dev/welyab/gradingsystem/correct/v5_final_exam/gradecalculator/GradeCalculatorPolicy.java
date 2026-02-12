package dev.welyab.gradingsystem.correct.v5_final_exam.gradecalculator;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.strategy.Strategy;

import java.math.BigDecimal;

public interface GradeCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
