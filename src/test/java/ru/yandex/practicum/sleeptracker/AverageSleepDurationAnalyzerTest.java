
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.AverageSleepDurationAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AverageSleepDurationAnalyzerTest {

    @Test
    public void shouldCalculateAverageDuration() {
        AverageSleepDurationAnalyzer analyzer =
                new AverageSleepDurationAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T10:00",
                        "2025-10-01T11:40",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T10:00",
                        "2025-10-02T13:20",
                        SleepQuality.NORMAL
                ),
                TestDataFactory.createSession(
                        "2025-10-03T10:00",
                        "2025-10-03T15:00",
                        SleepQuality.BAD
                )
        );

        SleepAnalysisResult<Double> result = analyzer.analyze(sessions);

        assertEquals(200.0, result.getValue(), 0.001);
    }

    @Test
    public void shouldCalculateAverageOfTwoSessions() {
        AverageSleepDurationAnalyzer analyzer =
                new AverageSleepDurationAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T10:00",
                        "2025-10-01T11:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T10:00",
                        "2025-10-02T12:00",
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult<Double> result = analyzer.analyze(sessions);

        assertEquals(90.0, result.getValue(), 0.001);
    }
}
