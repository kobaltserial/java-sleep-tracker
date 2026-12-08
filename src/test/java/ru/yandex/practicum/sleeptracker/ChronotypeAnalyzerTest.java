
package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.Chronotype;
import ru.yandex.practicum.sleeptracker.analyzer.ChronotypeAnalyzer;
import ru.yandex.practicum.sleeptracker.analyzer.SleepAnalysisResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChronotypeAnalyzerTest {

    private final ChronotypeAnalyzer analyzer =
            new ChronotypeAnalyzer();

    @Test
    public void shouldDetermineOwl() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.OWL, result.getValue());
    }

    @Test
    public void shouldDetermineLark() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T21:30",
                        "2025-10-02T06:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.LARK, result.getValue());
    }

    @Test
    public void shouldDeterminePigeon() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T22:30",
                        "2025-10-02T08:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldChoosePigeonWhenThereIsTie() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T21:30",
                        "2025-10-03T06:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldChooseMostFrequentChronotype() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T23:40",
                        "2025-10-03T09:40",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-03T21:30",
                        "2025-10-04T06:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.OWL, result.getValue());
    }

    @Test
    public void shouldIgnoreDaytimeSessions() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T14:00",
                        "2025-10-02T15:00",
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.OWL, result.getValue());
    }

    @Test
    public void shouldTreatSleepBeginningAt2300AsPigeon() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:00",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldTreatWakeUpAt0900AsPigeon() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T09:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldTreatSleepBeginningAt2200AsPigeon() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T22:00",
                        "2025-10-02T06:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldTreatWakeUpAt0700AsPigeon() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T21:30",
                        "2025-10-02T07:00",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.PIGEON, result.getValue());
    }

    @Test
    public void shouldCountTwoSessionsDuringOneNightAsOneNight() {
        List<SleepingSession> sessions = List.of(
                TestDataFactory.createSession(
                        "2025-10-01T23:30",
                        "2025-10-02T02:00",
                        SleepQuality.GOOD
                ),
                TestDataFactory.createSession(
                        "2025-10-02T03:00",
                        "2025-10-02T09:30",
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult<Chronotype> result = analyzer.analyze(sessions);

        assertEquals(Chronotype.OWL, result.getValue());
    }
}
