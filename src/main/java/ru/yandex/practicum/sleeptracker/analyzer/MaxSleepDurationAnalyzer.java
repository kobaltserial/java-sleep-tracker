package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MaxSleepDurationAnalyzer implements Analyzer<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Список сессий сна пуст");
        }

        long minutes = list.stream()
                .mapToLong(session ->
                        Duration.between(
                                session.getSleepBeginning(),
                                session.getSleepEnd()
                        ).toMinutes()
                ).max()
                .orElseThrow(() ->
                        new IllegalArgumentException("Не удалось определить максимальную продолжительность сна")
                );

        return new SleepAnalysisResult<>("Максимальная продолжительность сна (минуты) - ", minutes);
    }
}
