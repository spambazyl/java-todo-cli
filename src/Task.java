/** One to-do item. Stored as "0|text" when open and "1|text" when done. */
public final class Task {

    private final String text;
    private boolean done;

    public Task(String text, boolean done) {
        this.text = text;
        this.done = done;
    }

    public static Task fromLine(String line) {
        if (!line.startsWith("0|") && !line.startsWith("1|")) {
            throw new IllegalArgumentException("Unreadable line in task file: " + line);
        }
        return new Task(line.substring(2), line.charAt(0) == '1');
    }

    public String toLine() {
        return (done ? "1|" : "0|") + text;
    }

    public void markDone() {
        done = true;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        return (done ? "[x] " : "[ ] ") + text;
    }
}
