import java.util.ArrayList;
import java.util.Scanner;

public class EditorTask {
    public static void addTask(ArrayList<String> taskList, Scanner scanner) {
        // 1. Добавить дело

        System.out.print("Введите название задачи: ");
        String newTask = scanner.nextLine();

        taskList.add(newTask);

        System.out.println("Добавлено!");
        showTask(taskList);
    }

    public static void showTask(ArrayList<String> taskList) {
        // 2. Показать дела

        System.out.println("Ваш список дел:");
        for (int i = 0; i < taskList.size(); i++) {
            System.out.println((i + 1) + ". " + taskList.get(i));
        }
    }

    public static void deleteNumberTask(ArrayList<String> taskList, Scanner scanner) {
        // 3. Удалить дело по номеру

        System.out.print("Введите номер для удаления: ");
        int delNumTask = Integer.parseInt(scanner.nextLine()) - 1;

        if (delNumTask >= 0 && delNumTask < taskList.size()) {
            System.out.println("Удалено!");
            taskList.remove(delNumTask);
        } else {
            System.out.println("Нет дела с таким номером!");
        }

        showTask(taskList);
    }

    public static void deleteTextTask(ArrayList<String> taskList, Scanner scanner) {
        // 4. Удалить дело по названию

        System.out.print("Введите задачу для удаления: ");
        String delTextTask = scanner.nextLine();

        if (taskList.remove(delTextTask)) {
            System.out.println("Удалено!");
            taskList.remove(delTextTask);
        } else {
            System.out.println("Нет дела с таким текстом!");
        }

        showTask(taskList);
    }

    public static void deleteKeywordTask(ArrayList<String> taskList, Scanner scanner) {
        // 5. Удалить дело по ключевому слову

        ArrayList<String> delitList = new ArrayList<>();

        System.out.print("Введите ключевое слово для удаления: ");
        String delKeyTask = scanner.nextLine();

        boolean badStatus = false;

        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).contains(delKeyTask)) {
                delitList.add(taskList.get(i));
                badStatus = true;
            }
        }

        taskList.removeAll(delitList);

        if (badStatus) {
            System.out.println("Удалено!");
        } else {
            System.out.println("Нет дела с таким ключевым словом!");
        }

        showTask(taskList);
    }
}
