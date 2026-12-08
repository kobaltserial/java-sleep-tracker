
package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChronotypeAnalyzer implements Analyzer<Chronotype> {

    private LocalDate getNightDate(SleepingSession session) {
        LocalDateTime beginning = session.getSleepBeginning();

        if (beginning.toLocalTime().isBefore(LocalTime.NOON)) {
            return beginning.toLocalDate();
        }

        return beginning.toLocalDate().plusDays(1);
    }

    private boolean isNightSession(SleepingSession session) {
        LocalDate nightDate = getNightDate(session);

        LocalDateTime nightStart = nightDate.atStartOfDay();
        LocalDateTime nightEnd = nightDate.atTime(6, 0);

        return session.getSleepBeginning().isBefore(nightEnd)
                && session.getSleepEnd().isAfter(nightStart);
    }

    private Chronotype determineChronotype(
            List<SleepingSession> nightSessions
    ) {
        LocalDateTime sleepBeginning = nightSessions.stream()
                .map(SleepingSession::getSleepBeginning)
                .min(LocalDateTime::compareTo)
                .orElseThrow();

        LocalDateTime sleepEnd = nightSessions.stream()
                .map(SleepingSession::getSleepEnd)
                .max(LocalDateTime::compareTo)
                .orElseThrow();

        LocalTime beginningTime = sleepBeginning.toLocalTime();
        LocalTime endTime = sleepEnd.toLocalTime();

        if (beginningTime.isAfter(LocalTime.of(23, 0))
                && endTime.isAfter(LocalTime.of(9, 0))) {
            return Chronotype.OWL;
        }

        if (beginningTime.isBefore(LocalTime.of(22, 0))
                && endTime.isBefore(LocalTime.of(7, 0))) {
            return Chronotype.LARK;
        }

        return Chronotype.PIGEON;
    }

    @Override
    public SleepAnalysisResult<Chronotype> analyze(
            List<SleepingSession> sessions
    ) {
        Map<LocalDate, List<SleepingSession>> nightSessions = sessions.stream()
                .filter(this::isNightSession)
                .collect(Collectors.groupingBy(this::getNightDate));

        if (nightSessions.isEmpty()) {
            throw new IllegalStateException(
                    "Нет ночных сессий для определения хронотипа"
            );
        }

        List<Chronotype> chronotypes = nightSessions.values().stream()
                .map(this::determineChronotype)
                .collect(Collectors.toList());

        long owlCount = chronotypes.stream()
                .filter(type -> type == Chronotype.OWL)
                .count();

        long larkCount = chronotypes.stream()
                .filter(type -> type == Chronotype.LARK)
                .count();

        long pigeonCount = chronotypes.stream()
                .filter(type -> type == Chronotype.PIGEON)
                .count();

        long maxCount = Math.max(
                owlCount,
                Math.max(larkCount, pigeonCount)
        );

        boolean isTie =
                (owlCount == maxCount && larkCount == maxCount)
                        || (owlCount == maxCount && pigeonCount == maxCount)
                        || (larkCount == maxCount && pigeonCount == maxCount);

        Chronotype result;

        if (isTie) {
            result = Chronotype.PIGEON;
        } else if (owlCount == maxCount) {
            result = Chronotype.OWL;
        } else if (larkCount == maxCount) {
            result = Chronotype.LARK;
        } else {
            result = Chronotype.PIGEON;
        }

        return new SleepAnalysisResult<>("Ваш хронотип: ", result);
    }
}
