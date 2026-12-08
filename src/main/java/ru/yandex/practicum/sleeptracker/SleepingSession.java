package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;

public class SleepingSession {
    private final LocalDateTime sleepBeginning;
    private final LocalDateTime sleepEnd;
    private final SleepQuality sleepQuality;

    public SleepingSession(LocalDateTime sleepBeginning, LocalDateTime sleepEnd, SleepQuality sleepQuality) {
        this.sleepBeginning = sleepBeginning;
        this.sleepEnd = sleepEnd;
        this.sleepQuality = sleepQuality;
    }

    public LocalDateTime getSleepBeginning() {
        return sleepBeginning;
    }

    public LocalDateTime getSleepEnd() {
        return sleepEnd;
    }

    public SleepQuality getSleepQuality() {
        return sleepQuality;
    }
}