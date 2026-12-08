
package ru.yandex.practicum.sleeptracker.analyzer;

import java.util.List;

public class AnalyzerProvider {

    public static List<Analyzer<?>> getAnalyzers() {
        return List.of(
                new SessionCountAnalyzer(),
                new MinSleepDurationAnalyzer(),
                new MaxSleepDurationAnalyzer(),
                new AverageSleepDurationAnalyzer(),
                new BadSleepCountAnalyzer(),
                new SleeplessNightsAnalyzer(),
                new ChronotypeAnalyzer()
        );
    }
}
