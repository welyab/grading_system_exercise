package dev.welyab.gradingsystem.correct.v2_replacement_exam.v1;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

public class BestOfThreeWithRecoveryCalculation implements GradeCalculationPolicy {

    private static final int SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    @Override
    public BigDecimal calculate(Grades grades) {

        List<Grade> exams = grades.regularExams();

        BigDecimal initialAverage = average(exams);

        if (initialAverage.compareTo(new BigDecimal("7.0")) >= 0) {
            return initialAverage;
        }

        if (grades.recoveryExam().isEmpty()) {
            return initialAverage;
        }

        Grade lowest = exams.stream()
                .min(Comparator.comparing(Grade::value))
                .orElseThrow();

        List<Grade> adjusted = exams.stream()
                .filter(g -> g != lowest)
                .toList();

        List<Grade> finalGrades = List.of(
                adjusted.get(0),
                adjusted.get(1),
                grades.recoveryExam().get()
        );

        return average(finalGrades);
    }

    private BigDecimal average(List<Grade> grades) {
        BigDecimal sum = grades.stream()
                .map(Grade::value)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sum.divide(
                BigDecimal.valueOf(grades.size()),
                SCALE,
                ROUNDING_MODE
        );
    }
}
