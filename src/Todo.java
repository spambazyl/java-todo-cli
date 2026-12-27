import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/** Command line to-do list. */
public final class Todo {

    public static void main(String[] args) {
        try {
            run(args, new TaskStore(Path.of("tasks.txt")));
        } catch (IllegalArgumentException | IOException e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void run(String[] args, TaskStore store) throws IOException {
        String command = args.length == 0 ? "list" : args[0];
        List<Task> tasks = store.load();

        switch (command) {
            case "list":
                break;
            case "add":
                tasks.add(new Task(textFrom(args), false));
                break;
            case "done":
                tasks.get(indexFrom(args, tasks)).markDone();
                break;
            case "remove":
                tasks.remove(indexFrom(args, tasks));
                break;
            case "clear":
                tasks.removeIf(Task::isDone);
                break;
            default:
                throw new IllegalArgumentException(
                        "Unknown command '" + command + "'. Use list, add, done, remove or clear.");
        }

        if (!command.equals("list")) {
            store.save(tasks);
        }
        print(tasks);
    }

    private static String textFrom(String[] args) {
        String text = String.join(" ", Arrays.copyOfRange(args, 1, args.length))
                .replaceAll("\\s+", " ")
                .trim();
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Write the task after 'add'.");
        }
        return text;
    }

    private static int indexFrom(String[] args, List<Task> tasks) {
        if (args.length < 2) {
            throw new IllegalArgumentException("Give the task number.");
        }
        try {
            int index = Integer.parseInt(args[1]) - 1;
            if (index >= 0 && index < tasks.size()) {
                return index;
            }
        } catch (NumberFormatException e) {
            // Falls through to the error below.
        }
        throw new IllegalArgumentException("No task with number " + args[1] + ".");
    }

    private static void print(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Nothing to do.");
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}
