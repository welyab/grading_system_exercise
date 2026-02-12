package dev.welyab.gradingsystem.correct.v4_weights;


public interface GradeCalculationPolicyResolver {

    GradeCalculationPolicy resolve(Grades grades);
}
