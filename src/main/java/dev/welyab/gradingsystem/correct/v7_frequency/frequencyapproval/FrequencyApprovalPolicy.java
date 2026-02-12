package dev.welyab.gradingsystem.correct.v7_frequency.frequencyapproval;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.strategy.Strategy;

import java.math.BigDecimal;

public interface FrequencyApprovalPolicy extends Strategy<Grades, BigDecimal, Boolean> {
}
