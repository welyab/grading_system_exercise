package dev.welyab.gradingsystem.correct.v1_first_problem.v2;


import java.math.BigDecimal;

public interface GradeCalculationPolicy {

    BigDecimal calculate(Grades grades);
}
