package dev.welyab.gradingsystem.correct.v7_frequency.gradecalculator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.strategy.Strategy;

import java.math.BigDecimal;

public interface GradeCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
