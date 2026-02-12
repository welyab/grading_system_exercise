package dev.welyab.gradingsystem.correct.v6_grading_type;

import java.util.List;
import java.util.Optional;

public final class Grades {

    private final List<Grade> regularExams;
    private final Grade recoveryExam;
    private Grade finalExam;

    public Grades(List<Grade> regularExams, Grade recoveryExam, Grade finalExam) {
        this.finalExam = finalExam;
        if (regularExams == null || regularExams.size() != 3) {
            throw new IllegalArgumentException("Exactly 3 regular exams are required");
        }
        this.regularExams = List.copyOf(regularExams);
        this.recoveryExam = recoveryExam;
    }

    public Grades(List<Grade> regularExams, Grade recoveryExam) {
        this(regularExams, recoveryExam, null);
    }

    public Grades(List<Grade> regularExams) {
        this(regularExams, null, null);
    }

    public List<Grade> regularExams() {
        return regularExams;
    }

    public Optional<Grade> recoveryExam() {
        return Optional.ofNullable(recoveryExam);
    }

    public Optional<Grade> finalExam() {
        return Optional.ofNullable(finalExam);
    }
}
