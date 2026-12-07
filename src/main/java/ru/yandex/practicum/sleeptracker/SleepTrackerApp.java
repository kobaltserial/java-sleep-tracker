
package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    public static void main(String[] args) throws IOException {
        String filename = args[0];

        List<String> sleepInfo = SleepInfoLoader.loadSleepInfo(filename);

        SleepSessionParser sleepSessionParser = new SleepSessionParser();

        List<SleepingSession> sleepingSessions =
                sleepSessionParser.parseSessions(sleepInfo);

        List<Analyzer<?>> analyzers = AnalyzerProvider.getAnalyzers();

        analyzers.stream()
                .map(analyzer -> analyzer.analyze(sleepingSessions))
                .forEach(result ->
                        System.out.println(result.getDescription() + result.getValue())
                );
    }
}
