package repository;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Task;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private static final String FILE_PATH = "data/tasks.json";
    private final Gson gson = new Gson();

    public List<Task> loadTasks() {
        try (FileReader reader = new FileReader(FILE_PATH)) {
            Type listType = new TypeToken<ArrayList<Task>>() {}.getType();
            List<Task> tasks = gson.fromJson(reader, listType);
            return tasks != null ? tasks : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveTasks(List<Task> tasks) {
        try {
            Path path = Path.of(FILE_PATH);
            Files.createDirectories(path.getParent());

            try (FileWriter writer = new FileWriter(FILE_PATH)) {
                gson.toJson(tasks, writer);
            }
        } catch (Exception e) {
            System.out.println("Erro ao salvar tarefas: " + e.getMessage());
        }
    }
}
