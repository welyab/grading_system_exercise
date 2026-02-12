package dev.welyab.gradingsystem.correct.v3_multitask_exams;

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

    public BigDecimal value(
            int scale,
            RoundingMode roundingMode
    ) {
        BigDecimal sum = activities.stream()
                .map(Activity::value)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sum.divide(
                BigDecimal.valueOf(activities.size()),
                scale,
                roundingMode
        );
    }
}
