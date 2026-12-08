
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.MaxSleepDurationAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxSleepDurationAnalyzerTest {

    @Test
    public void shouldFindMaximumDuration() {
        MaxSleepDurationAnalyzer analyzer = new MaxSleepDurationAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T14:00",
                        "2025-10-02T14:45",
                        SleepQuality.NORMAL
                ),
                TestDataFactory.createSession(
                        "2025-10-03T10:00",
                        "2025-10-03T18:20",
                        SleepQuality.BAD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(500L, result.getValue());
    }

    @Test
    public void shouldFindMaximumDurationAmongDifferentSessions() {
        MaxSleepDurationAnalyzer analyzer = new MaxSleepDurationAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T10:00",
                        "2025-10-01T12:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T10:00",
                        "2025-10-02T18:20",
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(500L, result.getValue());
    }
}
