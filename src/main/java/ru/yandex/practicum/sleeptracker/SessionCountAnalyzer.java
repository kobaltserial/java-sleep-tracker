package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class SessionCountAnalyzer implements Analyzer<Integer> {
    @Override
    public SleepAnalysisResult<Integer> analyze(List<SleepingSession> list) {
        Integer sessionsCount = list.size();
        return new SleepAnalysisResult<>("Общее количество сессий сна - ", sessionsCount);
    }
}
