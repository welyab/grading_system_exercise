package dev.welyab.gradingsystem.correct.v5_final_exam.approval;

import dev.welyab.gradingsystem.correct.v5_final_exam.Grades;
import dev.welyab.gradingsystem.correct.v5_final_exam.strategy.Strategy;

import java.math.BigDecimal;

public interface ApprovalPolicy extends Strategy<Grades, BigDecimal, Boolean> {
}
