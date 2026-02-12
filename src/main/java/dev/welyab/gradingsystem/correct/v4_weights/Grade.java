package dev.welyab.gradingsystem.correct.v4_weights;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public final class Grade {

    private final List<Activity> activities;

    public Grade(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) {
            throw new IllegalArgumentException("Grade must have at least one activity");
        }
        this.activities = List.copyOf(activities);
    }

    public List<Activity> activities() {
        return activities;
    }

    public BigDecimal value(int scale, RoundingMode roundingMode) {

        BigDecimal weightedSum = activities.stream()
                .map(a -> a.value().multiply(a.weight()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalWeight = activities.stream()
                .map(Activity::weight)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return weightedSum.divide(
                totalWeight,
                scale,
                roundingMode
        );
    }

}
