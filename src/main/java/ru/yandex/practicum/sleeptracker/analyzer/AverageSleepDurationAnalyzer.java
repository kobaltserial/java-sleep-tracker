
package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class AverageSleepDurationAnalyzer implements Analyzer<Double> {

    @Override
    public SleepAnalysisResult<Double> analyze(List<SleepingSession> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Список сессий сна пуст");
        }

        double averageSleepDuration = list.stream()
                .mapToLong(session ->
                        Duration.between(
                                session.getSleepBeginning(),
                                session.getSleepEnd()
                        ).toMinutes()
                ).average()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Не удалось определить среднюю продолжительность сна"
                        )
                );

        double roundedAverage = Math.round(averageSleepDuration * 100.0) / 100.0;

        return new SleepAnalysisResult<>(
                "Средняя продолжительность сна (минуты, округлено до двух знаков) - ",
                roundedAverage
        );
    }
}
