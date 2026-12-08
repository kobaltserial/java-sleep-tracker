
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.SessionCountAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SessionCountAnalyzerTest {

    @Test
    public void shouldCountAllSessions() {
        SessionCountAnalyzer analyzer = new SessionCountAnalyzer();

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
                ),
                TestDataFactory.createSession(
                        "2025-10-03T14:00",
                        "2025-10-03T15:00",
                        SleepQuality.BAD
                )
        );

        SleepAnalysisResult<Integer> result = analyzer.analyze(sessions);

        assertEquals(3, result.getValue());
    }
}
