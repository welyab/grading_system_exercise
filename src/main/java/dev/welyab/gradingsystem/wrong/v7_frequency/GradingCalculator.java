package dev.welyab.gradingsystem.wrong.v7_frequency;

public class GradingCalculator {
    public int isApproved(
            double exam1[],
            double exam1Weights[],
            double exam2[],
            double exam2Weights[],
            double exam3[],
            double exam3Weights[],
            double replacement[],
            double replacementWeights[],
            double finalExam,
            int totalClasses,
            int frequency
    ) {
        validadeValues(exam1);
        validadeValues(exam1Weights);
        validadeValues(exam2);
        validadeValues(exam2Weights);
        validadeValues(exam3);
        validadeValues(exam3Weights);
        validadeValues(replacement);
        validadeValues(replacementWeights);
        if (finalExam < 0.0 || finalExam > 10.0) {
            throw new IllegalArgumentException("Wrong exam values");
        }
        if (totalClasses <= 0) {
            throw new IllegalArgumentException("Wrong value");
        }
        if (frequency < 0 || frequency > totalClasses) {
            throw new IllegalArgumentException("Wrong value");
        }
        double exam1Avg = calculateAverage(exam1, exam1Weights);
        double exam2Avg = calculateAverage(exam2, exam2Weights);
        double exam3Avg = calculateAverage(exam3, exam3Weights);
        double replacementAvg = calculateAverage(replacement, replacementWeights);
        boolean frequencyApproved = ((double) frequency / totalClasses) >= 0.75;
        if ((exam1Avg + exam2Avg + exam3Avg) / 3.0 < 7.0) {
            double sum = exam1Avg + exam2Avg + exam3Avg
                    - Math.min(exam1Avg, Math.min(exam2Avg, exam3Avg))
                    + replacementAvg;
            if (sum / 3.0 < 7.0) {
                if (((sum / 3.0) + finalExam) / 2.0 < 6.0) {
                    return frequencyApproved ? 4 : 6;
                } else {
                    return frequencyApproved ? 2 : 5;
                }
            } else {
                return frequencyApproved ? 1 : 5;
            }
        }
        return frequencyApproved ? 0 : 5;
    }

    private double calculateAverage(
            double values[],
            double wights[]
    ) {
        double sum = 0.0;
        double sum2 = 0.0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i] * wights[i];
            sum2 += wights[i];
        }
        return sum / sum2;
    }

    private void validadeValues(double values[]) {
        for (double x : values) {
            if (x < 0.0 || x > 10.0) {
                throw new IllegalArgumentException("Wrong exam values");
            }
        }
    }
}
