package ui.fx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Task;
import service.TaskService;

public class FxApp extends Application {

    private final TaskService service = new TaskService();
    private final ObservableList<Task> tasksUI = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        refresh();

        ListView<Task> listView = new ListView<>(tasksUI);
        listView.setPrefHeight(280);

        TextField input = new TextField();
        input.setPromptText("Descrição da tarefa");

        Button add = new Button("Adicionar");
        Button done = new Button("Concluir");
        Button remove = new Button("Remover");

        add.setOnAction(e -> {
            if (!input.getText().isBlank()) {
                service.addTask(input.getText());
                input.clear();
                refresh();
            }
        });

        done.setOnAction(e -> {
            Task t = listView.getSelectionModel().getSelectedItem();
            if (t != null) {
                service.completeTask(t.getId());
                refresh();
            }
        });

        remove.setOnAction(e -> {
            Task t = listView.getSelectionModel().getSelectedItem();
            if (t != null) {
                service.removeTask(t.getId());
                refresh();
            }
        });

        HBox buttons = new HBox(10, add, done, remove);
        VBox root = new VBox(12, listView, input, buttons);
        root.setPadding(new Insets(16));

        stage.setScene(new Scene(root, 420, 420));
        stage.setTitle("Task Manager - JavaFX");
        stage.show();
    }

    private void refresh() {
        tasksUI.setAll(service.listTasks());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
