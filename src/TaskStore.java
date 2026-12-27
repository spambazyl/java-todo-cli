import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** Loads tasks from a text file and saves them back. */
public final class TaskStore {

    private final Path file;

    public TaskStore(Path file) {
        this.file = file;
    }

    public List<Task> load() throws IOException {
        List<Task> tasks = new ArrayList<>();
        if (Files.exists(file)) {
            for (String line : Files.readAllLines(file)) {
                if (!line.isBlank()) {
                    tasks.add(Task.fromLine(line));
                }
            }
        }
        return tasks;
    }

    public void save(List<Task> tasks) throws IOException {
        Files.write(file, tasks.stream().map(Task::toLine).collect(Collectors.toList()));
    }
}
