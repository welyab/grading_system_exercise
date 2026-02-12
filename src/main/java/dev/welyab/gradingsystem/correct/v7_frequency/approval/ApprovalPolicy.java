package dev.welyab.gradingsystem.correct.v7_frequency.approval;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;
import dev.welyab.gradingsystem.correct.v7_frequency.strategy.Strategy;

import java.math.BigDecimal;

public interface ApprovalPolicy extends Strategy<Grades, BigDecimal, Boolean> {
}
