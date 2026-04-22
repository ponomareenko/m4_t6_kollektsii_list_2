import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> taskList = new ArrayList<>();

        int input = -1;

        while (input != 0) {
            System.out.println();
            selectOperation();

            try {
                input = Integer.parseInt(scanner.nextLine());
                System.out.println("Ваш выбор: " + input);
            } catch (NumberFormatException e) {
                System.out.println("Введите корректную операцию!");
            }

            switch (input) {
                case 0:
                    System.out.println("Вы вышли из программы!");
                    break;
                case 1:
                    // 1. Добавить дело
                    EditorTask.addTask(taskList, scanner);
                    break;
                case 2:
                    // 2. Показать дела
                    EditorTask.showTask(taskList);
                    break;
                case 3:
                    // 3. Удалить дело по номеру
                    EditorTask.deleteNumberTask(taskList, scanner);
                    break;
                case 4:
                    // 4. Удалить дело по названию
                    EditorTask.deleteTextTask(taskList, scanner);
                    break;
                case 5:
                    // 5. Удалить дело по ключевому слову
                    EditorTask.deleteKeywordTask(taskList, scanner);
                    break;
                default:
                    System.out.println("Нет такой операции!");
            }
        }
    }

    public static void selectOperation() {
        System.out.println("Выберите операцию:\n" +
                "0. Выход из программы\n" +
                "1. Добавить дело\n" +
                "2. Показать дела\n" +
                "3. Удалить дело по номеру\n" +
                "4. Удалить дело по названию\n" +
                "5. Удалить дело по ключевому слову");
    }
}