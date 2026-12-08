
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.MinSleepDurationAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinSleepDurationAnalyzerTest {

    @Test
    public void shouldFindMinimumDuration() {
        MinSleepDurationAnalyzer analyzer = new MinSleepDurationAnalyzer();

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
                        "2025-10-03T23:00",
                        "2025-10-04T06:00",
                        SleepQuality.BAD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(45L, result.getValue());
    }

    @Test
    public void shouldFindMinimumDurationAmongDifferentSessions() {
        MinSleepDurationAnalyzer analyzer = new MinSleepDurationAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T10:00",
                        "2025-10-01T12:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T10:00",
                        "2025-10-02T11:15",
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(75L, result.getValue());
    }
}
