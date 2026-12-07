package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class AverageSleepDurationAnalyzer implements Analyzer<Double> {

    @Override
    public SleepAnalysisResult<Double> analyze(List<SleepingSession> list) {
        Double averageSleepDuration = list.stream()
                .mapToLong(session ->
                        Duration.between(
                                session.getSleepBeginning(),
                                session.getSleepEnd()
                        ).toMinutes()
                ).average()
                .orElseThrow();
        double roundedAverage = Math.round(averageSleepDuration * 100.0) / 100.0;

        return new SleepAnalysisResult<>(
                "Средняя продолжительность сна (минуты, округлено до двух знаков) - ",
                roundedAverage
        );
    }

}
