package dev.welyab.gradingsystem.correct.v2_replacement_exam.v1;

import java.util.List;
import java.util.Optional;

public final class Grades {

    private final List<Grade> regularExams;
    private final Grade recoveryExam;

    public Grades(List<Grade> regularExams, Grade recoveryExam) {
        if (regularExams == null || regularExams.size() != 3) {
            throw new IllegalArgumentException("Exactly 3 regular exams are required");
        }
        this.regularExams = List.copyOf(regularExams);
        this.recoveryExam = recoveryExam;
    }

    public Grades(List<Grade> regularExams) {
        this(regularExams, null);
    }

    public List<Grade> regularExams() {
        return regularExams;
    }

    public Optional<Grade> recoveryExam() {
        return Optional.ofNullable(recoveryExam);
    }
}
