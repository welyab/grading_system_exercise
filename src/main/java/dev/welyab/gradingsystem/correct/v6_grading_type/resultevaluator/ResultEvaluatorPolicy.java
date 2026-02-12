package dev.welyab.gradingsystem.correct.v6_grading_type.resultevaluator;

import dev.welyab.gradingsystem.correct.v6_grading_type.Result;
import dev.welyab.gradingsystem.correct.v6_grading_type.strategy.Strategy;

public interface ResultEvaluatorPolicy extends Strategy<ResultInformation, ResultInformation, Result> {
}
