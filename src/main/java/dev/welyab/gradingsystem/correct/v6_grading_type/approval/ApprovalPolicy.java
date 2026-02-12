package dev.welyab.gradingsystem.correct.v6_grading_type.approval;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;
import dev.welyab.gradingsystem.correct.v6_grading_type.strategy.Strategy;

import java.math.BigDecimal;

public interface ApprovalPolicy extends Strategy<Grades, BigDecimal, Boolean> {
}
