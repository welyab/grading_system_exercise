package dev.welyab.gradingsystem.correct.v5_final_exam.strategy;

public interface Strategy<SelectorType, ObjectType, ResultType> {
    boolean supports(SelectorType selectorType);
    ResultType execute(ObjectType objectType);
}
