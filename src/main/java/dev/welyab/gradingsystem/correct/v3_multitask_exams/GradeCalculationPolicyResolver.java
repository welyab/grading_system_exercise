package dev.welyab.gradingsystem.correct.v3_multitask_exams;


public interface GradeCalculationPolicyResolver {

    GradeCalculationPolicy resolve(Grades grades);
}
