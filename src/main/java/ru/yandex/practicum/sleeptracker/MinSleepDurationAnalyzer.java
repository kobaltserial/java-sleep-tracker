package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MinSleepDurationAnalyzer implements Analyzer<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> list) {
        long minutes = list.stream()
                .mapToLong(session ->
                        Duration.between(
                                session.getSleepBeginning(),
                                session.getSleepEnd()
                        ).toMinutes()
                ).min()
                .orElseThrow();
        return new SleepAnalysisResult<>("Минимальная продолжительность сна (минуты) - ", minutes);
    }

}
