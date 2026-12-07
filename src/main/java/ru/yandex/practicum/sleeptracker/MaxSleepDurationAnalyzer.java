package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MaxSleepDurationAnalyzer implements Analyzer<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> list) {
        long minutes = list.stream()
                .mapToLong(session ->
                        Duration.between(
                                session.getSleepBeginning(),
                                session.getSleepEnd()
                        ).toMinutes()
                ).max()
                .orElseThrow();
        return new SleepAnalysisResult<>("Максимальная продолжительность сна (минуты) - ", minutes);
    }

}
