
package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.LongStream;

public class SleeplessNightsAnalyzer implements Analyzer<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            throw new IllegalArgumentException("Список сессий сна пуст");
        }

        SleepingSession firstSession = sessions.get(0);
        SleepingSession lastSession = sessions.get(sessions.size() - 1);

        LocalDate firstNightDate = getFirstNightDate(firstSession);
        LocalDate endExclusiveDate = getEndExclusiveDate(lastSession);

        Period period = Period.between(firstNightDate, endExclusiveDate);

        long totalNights = ChronoUnit.DAYS.between(
                firstNightDate,
                firstNightDate.plus(period)
        );

        long sleeplessNights = LongStream.range(0, totalNights)
                .mapToObj(firstNightDate::plusDays)
                .filter(date -> isSleeplessNight(date, sessions))
                .count();

        return new SleepAnalysisResult<>(
                "Количество бессонных ночей - ",
                sleeplessNights
        );
    }

    private LocalDate getFirstNightDate(SleepingSession firstSession) {

        LocalDateTime beginning = firstSession.getSleepBeginning();

        if (beginning.toLocalTime().isBefore(LocalTime.NOON)) {
            return beginning.toLocalDate();
        }

        return beginning.toLocalDate().plusDays(1);
    }

    private LocalDate getEndExclusiveDate(SleepingSession lastSession) {

        LocalDateTime end = lastSession.getSleepEnd();

        if (end.toLocalTime().equals(LocalTime.MIDNIGHT)) {
            return end.toLocalDate();
        }

        return end.toLocalDate().plusDays(1);
    }

    private boolean isSleeplessNight(
            LocalDate nightDate,
            List<SleepingSession> sessions
    ) {

        LocalDateTime nightStart = nightDate.atStartOfDay();
        LocalDateTime nightEnd = nightDate.atTime(6, 0);

        return sessions.stream().noneMatch(session ->
                session.getSleepBeginning().isBefore(nightEnd)
                        && session.getSleepEnd().isAfter(nightStart)
        );
    }
}
