package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

public interface Analyzer<T> {
    SleepAnalysisResult<T> analyze(List<SleepingSession> list);
}
