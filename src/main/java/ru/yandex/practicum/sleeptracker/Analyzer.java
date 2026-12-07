package ru.yandex.practicum.sleeptracker;

import java.util.List;

public interface Analyzer<T> {
    SleepAnalysisResult<T> analyze (List<SleepingSession> list);
}
