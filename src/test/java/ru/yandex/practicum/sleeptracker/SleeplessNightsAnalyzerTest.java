
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.analyzer.SleeplessNightsAnalyzer;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SleeplessNightsAnalyzerTest {

    private final SleeplessNightsAnalyzer analyzer =
            new SleeplessNightsAnalyzer();

    @Test
    public void shouldReturnZeroWhenAllNightsHaveSleep() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T23:00",
                        "2025-10-03T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-03T23:00",
                        "2025-10-04T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(0L, result.getValue());
    }

    @Test
    public void shouldCountMissingNight() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-03T23:00",
                        "2025-10-04T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(1L, result.getValue());
    }

    @Test
    public void shouldHandleMonthTransition() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-31T23:00",
                        "2025-11-01T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-11-02T23:00",
                        "2025-11-03T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(1L, result.getValue());
    }

    @Test
    public void shouldCountNightWhenSleepStartsAtSixAsSleepless() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T06:00",
                        "2025-10-01T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(1L, result.getValue());
    }


    @Test
    public void shouldHandleYearTransition() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-12-31T23:00",
                        "2026-01-01T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2026-01-02T23:00",
                        "2026-01-03T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(1L, result.getValue());
    }

}
