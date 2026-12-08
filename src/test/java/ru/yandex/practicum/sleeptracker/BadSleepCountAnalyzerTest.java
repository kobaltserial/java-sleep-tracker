
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.BadSleepCountAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BadSleepCountAnalyzerTest {

    @Test
    public void shouldCountBadSleepSessions() {
        BadSleepCountAnalyzer analyzer = new BadSleepCountAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T23:00",
                        "2025-10-03T07:00",
                        SleepQuality.BAD
                ),
                TestDataFactory.createSession(
                        "2025-10-03T23:00",
                        "2025-10-04T07:00",
                        SleepQuality.NORMAL
                ),
                TestDataFactory.createSession(
                        "2025-10-04T23:00",
                        "2025-10-05T07:00",
                        SleepQuality.BAD
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(2L, result.getValue());
    }

    @Test
    public void shouldReturnZeroWhenThereAreNoBadSessions() {
        BadSleepCountAnalyzer analyzer = new BadSleepCountAnalyzer();

        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T23:00",
                        "2025-10-03T07:00",
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult<Long> result = analyzer.analyze(sessions);

        assertEquals(0L, result.getValue());
    }
}
