# java-todo-cli

A to-do list for the terminal, written in plain Java with no dependencies. Tasks are kept in a `tasks.txt` file in the folder you run it from.

## Run

Needs Java 11 or newer.

```
javac -d out src/*.java
java -cp out Todo add Buy milk
java -cp out Todo done 1
```

```
1. [x] Buy milk
```

## Commands

| Command | What it does |
| --- | --- |
| `list` | Shows all tasks (default) |
| `add <text>` | Adds a task |
| `done <number>` | Marks a task as done |
| `remove <number>` | Deletes a task |
| `clear` | Deletes all finished tasks |

## Structure

- `Task.java` is a single item and its file format
- `TaskStore.java` reads and writes the file
- `Todo.java` handles the commands
