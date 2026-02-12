package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Grades;

public class ResultInformation {
    private final boolean approved;
    private final Grades grades;

    public ResultInformation(
            boolean approved,
            Grades grades
    ) {
        this.approved = approved;
        this.grades = grades;
    }

    public boolean isApproved() {
        return approved;
    }

    public Grades getGrades() {
        return grades;
    }
}
