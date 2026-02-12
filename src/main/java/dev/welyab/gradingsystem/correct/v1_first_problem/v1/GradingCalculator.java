package dev.welyab.gradingsystem.correct.v1_first_problem.v1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class GradingCalculator {
    private static final BigDecimal MAX_GRADE = new BigDecimal("10.0");
    private static final BigDecimal PASSING_GRADE = new BigDecimal("7.0");
    private static final BigDecimal EXAMS_COUNT = new BigDecimal("3.0");
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private static final int SCALE = 1;

    private final BigDecimal firstExam;
    private final BigDecimal secondExam;
    private final BigDecimal thirdExam;

    public GradingCalculator(
            BigDecimal firstExam,
            BigDecimal secondExam,
            BigDecimal thirdExam
    ) {
        validateExamGrade("firstExam", firstExam);
        validateExamGrade("secondExam", secondExam);
        validateExamGrade("thirdExam", thirdExam);
        this.firstExam = firstExam;
        this.secondExam = secondExam;
        this.thirdExam = thirdExam;
    }

    private BigDecimal getAverageGrade() {
        return firstExam
                .add(secondExam)
                .add(thirdExam)
                .divide(EXAMS_COUNT, SCALE, ROUNDING_MODE);
    }

    public boolean isApproved() {
        return getAverageGrade().compareTo(PASSING_GRADE) >= 0;
    }

    private static void validateExamGrade(
            String examDescription,
            BigDecimal grade
    ) {
        if (grade == null
                || grade.compareTo(BigDecimal.ZERO) < 0
                || grade.compareTo(MAX_GRADE) > 0) {
            throw new IllegalArgumentException(
                    "'%s' must be between 0.0 and 10.0".formatted(examDescription)
            );
        }
    }
}
