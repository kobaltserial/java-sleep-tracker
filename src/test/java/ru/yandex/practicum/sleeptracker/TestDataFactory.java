
package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;

public class TestDataFactory {

    public static SleepingSession createSession(
            String beginning,
            String end,
            SleepQuality quality
    ) {
        return new SleepingSession(
                LocalDateTime.parse(beginning),
                LocalDateTime.parse(end),
                quality
        );
    }
}
