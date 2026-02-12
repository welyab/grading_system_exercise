package dev.welyab.gradingsystem.correct.v7_frequency.frequencycalculator.factory;

import dev.welyab.gradingsystem.correct.v7_frequency.Grades;

public interface FrequencyCalculatorPolicyFactoryProvider {
    FrequencyCalculatorPolicyFactory getFactory(Grades grades);
}
