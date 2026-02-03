package service;

import model.Task;
import repository.TaskRepository;

import java.util.Comparator;
import java.util.List;

public class TaskService {

    private final TaskRepository repository;
    private final List<Task> tasks;

    public TaskService() {
        repository = new TaskRepository();
        tasks = repository.loadTasks();
    }

    public void addTask(String description) {
        int id = getNextId();
        tasks.add(new Task(id, description));
        repository.saveTasks(tasks);
    }

    public List<Task> listTasks() {
        return tasks;
    }

    public boolean completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompleted(true);
                repository.saveTasks(tasks);
                return true;
            }
        }
        return false;
    }

    public boolean removeTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) repository.saveTasks(tasks);
        return removed;
    }

    private int getNextId() {
        return tasks.stream()
                .max(Comparator.comparingInt(Task::getId))
                .map(t -> t.getId() + 1)
                .orElse(1);
    }
}
