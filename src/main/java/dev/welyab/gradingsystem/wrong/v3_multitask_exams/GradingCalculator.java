package dev.welyab.gradingsystem.wrong.v3_multitask_exams;

public class GradingCalculator {
    public boolean isApproved(
            double exam1[],
            double exam2[],
            double exam3[],
            double replacement[]
    ) {
        validadeValues(exam1);
        validadeValues(exam2);
        validadeValues(exam3);
        validadeValues(replacement);
        double exam1Avg = calculateAverage(exam1);
        double exam2Avg = calculateAverage(exam2);
        double exam3Avg = calculateAverage(exam3);
        double replacementAvg = calculateAverage(replacement);
        if ((exam1Avg + exam2Avg + exam3Avg) / 3.0 < 7.0) {
            double sum = exam1Avg + exam2Avg + exam3Avg
                    - Math.min(exam1Avg, Math.min(exam2Avg, exam3Avg))
                    + replacementAvg;
            if (sum / 3.0 < 7.0) {
                return false;
            }
        }
        return true;
    }

    private double calculateAverage(double values[]) {
        double sum = 0.0;
        for (double x : values) {
            sum += x;
        }
        return sum / values.length;
    }

    private void validadeValues(double values[]) {
        for (double x : values) {
            if (x < 0.0 || x > 10.0) {
                throw new IllegalArgumentException("Wrong exam values");
            }
        }
    }
}
