package dev.welyab.gradingsystem.correct.v6_grading_type.gradecalculator.regulargrade;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.strategy.Strategy;

import java.math.BigDecimal;

public interface RegularGradeCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
