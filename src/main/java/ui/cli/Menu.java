package ui.cli;

import service.TaskService;

import java.util.Scanner;

public class Menu {

    private final TaskService service;
    private final Scanner scanner;

    public Menu() {
        service = new TaskService();
        scanner = new Scanner(System.in);
    }

    public void show() {
        int option;

        do {
            printMenu();
            option = readInt("Escolha uma opçao: ");

            switch (option) {
                case 1 -> add();
                case 2 -> list();
                case 3 -> complete();
                case 4 -> remove();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opçao inválida.");
            }

        } while (option != 0);
    }

    private void printMenu() {
        System.out.println("\n=== TASK MANAGER ===");
        System.out.println("1. Adicionar tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Concluir tarefa");
        System.out.println("4. Remover tarefa");
        System.out.println("0. Sair");
    }

    private void add() {
        System.out.print("Descriçao: ");
        String description = scanner.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("A descriçao nao pode ser vazia.");
            return;
        }

        service.addTask(description);
        System.out.println("Tarefa adicionada!");
    }

    private void list() {
        var tasks = service.listTasks();

        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        tasks.forEach(System.out::println);
    }

    private void complete() {
        int id = readInt("ID da tarefa para concluir: ");
        boolean ok = service.completeTask(id);

        if (ok) System.out.println("Tarefa concluída!");
        else System.out.println("Nao encontrei tarefa com esse ID.");
    }

    private void remove() {
        int id = readInt("ID da tarefa para remover: ");
        boolean ok = service.removeTask(id);

        if (ok) System.out.println("Tarefa removida!");
        else System.out.println("Nao encontrei tarefa com esse ID.");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);

            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }
}
