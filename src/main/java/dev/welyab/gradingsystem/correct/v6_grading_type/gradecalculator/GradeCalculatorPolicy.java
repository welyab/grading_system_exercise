package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.strategy.Strategy;

import java.math.BigDecimal;

public interface GradeCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
