package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class SleepSessionParser {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public SleepingSession parseSession(String line) {
        String[] parts = line.split(";", -1);

        if (parts.length != 3) {
            throw new IllegalArgumentException(
                    "Некорректная запись сна: ожидалось 3 значения, получено " + parts.length
            );
        }

        LocalDateTime sleepBeginning;
        LocalDateTime sleepEnd;
        SleepQuality sleepQuality;

        try {
            sleepBeginning = LocalDateTime.parse(parts[0], formatter);
            sleepEnd = LocalDateTime.parse(parts[1], formatter);
        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException("Некорректный формат даты или времени: " + line, e);
        }

        try {
            sleepQuality = SleepQuality.valueOf(parts[2]);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Неизвестное качество сна: " + parts[2], e);
        }

        return new SleepingSession(sleepBeginning, sleepEnd, sleepQuality);
    }

    public List<SleepingSession> parseSessions(List<String> lines) {
        return lines.stream().map(this::parseSession).collect(Collectors.toList());
    }
}
