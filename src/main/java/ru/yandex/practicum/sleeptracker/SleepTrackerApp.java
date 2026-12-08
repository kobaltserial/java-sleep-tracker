
package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.analyzer.Analyzer;
import ru.yandex.practicum.sleeptracker.analyzer.AnalyzerProvider;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Укажите путь к файлу с логом сна в аргументах запуска.");
            return;
        }
        String filename = args[0];
        List<String> sleepInfo = SleepInfoLoader.loadSleepInfo(filename);

        SleepSessionParser sleepSessionParser = new SleepSessionParser();

        List<SleepingSession> sleepingSessions =
                sleepSessionParser.parseSessions(sleepInfo);

        List<Analyzer<?>> analyzers = AnalyzerProvider.getAnalyzers();

        analyzers.stream()
                .map(analyzer -> analyzer.analyze(sleepingSessions))
                .forEach(System.out::println);
    }
}
