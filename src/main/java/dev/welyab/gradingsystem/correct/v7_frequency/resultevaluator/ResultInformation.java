package dev.welyab.gradingsystem.correct.v7_frequency.resultevaluator;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public class ResultInformation {
    private final boolean approvedByGrade;
    private final boolean approvedByFrequency;
    private final Grades grades;

    public ResultInformation(
            boolean approvedByGrade,
            boolean approvedByFrequency,
            Grades grades
    ) {
        this.approvedByGrade = approvedByGrade;
        this.approvedByFrequency = approvedByFrequency;
        this.grades = grades;
    }

    public boolean isApprovedByGrade() {
        return approvedByGrade;
    }

    public boolean isApprovedByFrequency() {
        return approvedByFrequency;
    }

    public Grades getGrades() {
        return grades;
    }
}
