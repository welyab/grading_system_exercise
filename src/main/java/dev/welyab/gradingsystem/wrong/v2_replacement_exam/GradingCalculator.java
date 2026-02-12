package dev.welyab.gradingsystem.wrong.v2_replacement_exam;

public class GradingCalculator {
    public boolean isApproved(
            double exam1,
            double exam2,
            double exam3,
            double replacement
    ) {
        if ((exam1 < 0.0 || exam1 > 10.0)
                || (exam2 < 0.0 || exam2 > 10.0)
                || (exam3 < 0.0 || exam3 > 10.0)
                || (replacement < 0.0 || replacement > 10.0)) {
            throw new IllegalArgumentException("Wrong exam values");
        }
        if ((exam1 + exam2 + exam3) / 3.0 < 7.0) {
            double sum = exam1 + exam2 + exam3
                    - Math.min(exam1, Math.min(exam2, exam3))
                    + replacement;
            if (sum / 3.0 < 7.0) {
                return false;
            }
        }
        return true;
    }
}
