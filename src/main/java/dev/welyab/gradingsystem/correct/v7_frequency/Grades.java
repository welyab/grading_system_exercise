package dev.welyab.gradingsystem.correct.v7_frequency;

import java.util.List;
import java.util.Optional;

public final class Grades {

    private final List<Grade> regularExams;
    private final Grade recoveryExam;
    private final Grade finalExam;
    private final Integer totalClasses;
    private final Integer classesAttendanceCount;

    public Grades(
            List<Grade> regularExams,
            Grade recoveryExam,
            Grade finalExam,
            Integer totalClasses,
            Integer classesAttendanceCount
    ) {
        this.finalExam = finalExam;
        if (regularExams == null || regularExams.size() != 3) {
            throw new IllegalArgumentException("Exactly 3 regular exams are required");
        }
        this.regularExams = List.copyOf(regularExams);
        this.recoveryExam = recoveryExam;
        this.totalClasses = totalClasses;
        this.classesAttendanceCount = classesAttendanceCount;
    }

    public Grades(
            List<Grade> regularExams,
            Grade recoveryExam,
            Integer totalClasses,
            Integer classesAttendanceCount
    ) {
        this(
                regularExams,
                recoveryExam,
                null,
                totalClasses,
                classesAttendanceCount
        );
    }

    public Grades(
            List<Grade> regularExams,
            Integer totalClasses,
            Integer classesAttendanceCount
    ) {
        this(
                regularExams,
                null,
                null,
                totalClasses,
                classesAttendanceCount
        );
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

    public Integer totalClasses() {
        return totalClasses;
    }

    public Integer classesAttendanceCount() {
        return classesAttendanceCount;
    }
}
