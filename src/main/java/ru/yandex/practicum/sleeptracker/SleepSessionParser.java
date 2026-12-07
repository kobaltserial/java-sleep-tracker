package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class SleepSessionParser {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public SleepingSession parseSession(String line) {
        String[] parts = line.split(";");
        LocalDateTime sleepBeginning = LocalDateTime.parse(parts[0], formatter);
        LocalDateTime sleepEnd = LocalDateTime.parse(parts[1], formatter);
        SleepQuality sleepQuality = SleepQuality.valueOf(parts[2]);
        return new SleepingSession(sleepBeginning, sleepEnd, sleepQuality);
    }

    public List<SleepingSession> parseSessions(List<String> lines) {
        return lines.stream().map(this::parseSession).collect(Collectors.toList());
    }
}
