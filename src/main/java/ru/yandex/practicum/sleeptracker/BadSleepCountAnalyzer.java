package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class BadSleepCountAnalyzer implements Analyzer<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> list) {
        long badSleepCount = list.stream()
                .filter(session -> session.getSleepQuality() == SleepQuality.BAD)
                .count();
        return new SleepAnalysisResult<>("Количество сессий с плохим качеством сна - ", badSleepCount);
    }

}
