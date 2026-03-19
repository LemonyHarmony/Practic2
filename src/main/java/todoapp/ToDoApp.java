package todoapp;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoApp {
    private static final String FILE_NAME="tasks.txt";
    private static ArrayList<Task> tasks=new ArrayList<>();
    private static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();
        boolean exit=false;
        while (!exit) {
            printMenu();
            int choice=readInt("Выберите пункт: ");
            switch (choice) {
                case 1:
                    showTasks();
                    break;
                case 2:
                    addTask();
                    break;
                case 3:
                    deleteTask();
                    break;
                case 4:
                    editTask();
                    break;
                case 5:
                    exit = true;
                    System.out.println("До свидания!");
                    break;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n Меню ");
        System.out.println("1. Показать задачи");
        System.out.println("2. Добавить задачу");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Редактировать задачу");
        System.out.println("5. Выход");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Ошибка! Введите число.");
            scanner.next();
            System.out.print(prompt);
        }
        int num=scanner.nextInt();
        scanner.nextLine();
        return num;
    }

    private static void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
        } else {
            System.out.println("\nСписок задач:");
            for (int i=0; i<tasks.size(); i++) {
                System.out.println((i+1)+". "+tasks.get(i));
            }
        }
    }

    private static void addTask() {
        System.out.print("Введите описание задачи: ");
        String description=scanner.nextLine().trim();
        if (description.isEmpty()) {
            System.out.println("Описание не может быть пустым.");
            return;
        }
        tasks.add(new Task(description));
        saveToFile();
        System.out.println("Задача добавлена.");
    }

    private static void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("Нет задач для удаления.");
            return;
        }
        showTasks();
        int index=readInt("Введите номер задачи для удаления: ") - 1;
        if (index>=0&&index<tasks.size()) {
            Task removed=tasks.remove(index);
            saveToFile();
            System.out.println("Задача \""+removed.getDescription()+"\" удалена.");
        } else {
            System.out.println("Задачи с таким номером нет.");
        }
    }

    private static void editTask() {
        if (tasks.isEmpty()) {
            System.out.println("Нет задач для редактирования.");
            return;
        }
        showTasks();
        int index=readInt("Введите номер задачи для редактирования: ") - 1;
        if (index>=0 && index<tasks.size()) {
            System.out.print("Введите новое описание: ");
            String newDesc=scanner.nextLine().trim();
            if (newDesc.isEmpty()) {
                System.out.println("Описание не может быть пустым.");
                return;
            }
            tasks.get(index).setDescription(newDesc);
            saveToFile();
            System.out.println("Задача обновлена.");
        } else {
            System.out.println("Задачи с таким номером нет.");
        }
    }
    private static void loadFromFile() {
        try (BufferedReader reader=new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line=reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    tasks.add(new Task(line));
                }
            }
            System.out.println("Загружено "+tasks.size()+" задач(и) из файла.");
        } catch (FileNotFoundException e) {
            System.out.println("Файл задач не найден. Будет создан новый при сохранении.");
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.println(task.getDescription());
            }
            System.out.println("Задачи сохранены в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: "+e.getMessage());
        }
    }
}