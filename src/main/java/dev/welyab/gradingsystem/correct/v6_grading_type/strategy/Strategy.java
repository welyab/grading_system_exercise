package dev.welyab.gradingsystem.correct.v6_grading_type.strategy;

public interface Strategy<SelectorType, ObjectType, ResultType> {
    boolean supports(SelectorType selectorType);
    ResultType execute(ObjectType objectType);
}
