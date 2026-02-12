package dev.welyab.gradingsystem.correct.v6_grading_type;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public final class Grade {

    private final List<Task> activities;

    public Grade(List<Task> activities) {
        if (activities == null || activities.isEmpty()) {
            throw new IllegalArgumentException("Grade must have at least one activity");
        }
        this.activities = List.copyOf(activities);
    }

    public List<Task> activities() {
        return activities;
    }

    public BigDecimal value(int scale, RoundingMode roundingMode) {

        BigDecimal weightedSum = activities.stream()
                .map(a -> a.value().multiply(a.weight()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalWeight = activities.stream()
                .map(Task::weight)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return weightedSum.divide(
                totalWeight,
                scale,
                roundingMode
        );
    }

}
