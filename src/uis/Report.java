package uis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Отчёт, формируемый деканатом. */
public class Report {
    private final String title;
    private final List<String> lines = new ArrayList<>();

    public Report(String title) { this.title = title; }

    public void addLine(String line) { lines.add(line); }

    /** UC: Экспортировать отчёт в файл (extend). */
    public void exportToText(Path path) throws IOException {
        Files.writeString(path, toString());
    }

    public String getTitle() { return title; }
    public List<String> getLines() { return Collections.unmodifiableList(lines); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(title).append(System.lineSeparator());
        for (String l : lines) sb.append(" - ").append(l).append(System.lineSeparator());
        return sb.toString();
    }
}
