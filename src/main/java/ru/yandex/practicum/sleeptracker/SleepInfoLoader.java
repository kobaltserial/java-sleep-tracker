package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepInfoLoader {
    public static List<String> loadSleepInfo(String filename) throws IOException {
        List<String> sleepInfo;
        try (Stream<String> lines = Files.lines(Path.of(filename))) {
            sleepInfo = lines.collect(Collectors.toList());
        }

        if (sleepInfo.isEmpty()) {
            throw new IllegalStateException("Файл пуст");
        }

        return sleepInfo;
    }
}
