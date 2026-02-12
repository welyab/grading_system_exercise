package dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.strategy.Strategy;

import java.math.BigDecimal;

public interface FrequencyCalculatorPolicy extends Strategy<Grades, Grades, BigDecimal> {
}
