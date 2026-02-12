package dev.welyab.gradingsystem.correct.v1_first_problem.v2;

import java.util.List;

public final class Grades {

    private final List<Grade> exams;

    public Grades(List<Grade> exams) {
        if (exams == null || exams.isEmpty()) {
            throw new IllegalArgumentException("Grades cannot be empty");
        }
        this.exams = List.copyOf(exams);
    }

    public List<Grade> exams() {
        return exams;
    }
}
