package dev.welyab.gradingsystem.correct.v7_frequency.strategy;

public interface Strategy<SelectorType, ObjectType, ResultType> {
    boolean supports(SelectorType selectorType);
    ResultType execute(ObjectType objectType);
}
