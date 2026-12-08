
package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MinSleepDurationAnalyzer implements Analyzer<Long> {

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
                ).min()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Не удалось определить минимальную продолжительность сна"
                        )
                );

        return new SleepAnalysisResult<>("Минимальная продолжительность сна (минуты) - ", minutes);
    }
}
