package dev.welyab.gradingsystem.wrong.v1_first_problem;

public class GradingCalculator {
    public boolean isApproved(
            double exam1,
            double exam2,
            double exam3
    ) {
        if ((exam1 < 0.0 || exam1 > 10.0)
                || (exam2 < 0.0 || exam2 > 10.0)
                || (exam3 < 0.0 || exam3 > 10.0)) {
            throw new IllegalArgumentException("Wrong exam values");
        }
        if ((exam1 + exam2 + exam3) / 3.0 < 7.0) {
            return false;
        }
        return true;
    }
}
