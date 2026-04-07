import repository.NoteRepository;
import repository.impl.NoteRepositoryImpl;
import command.CommandReader;
import command.CommandType;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1. Аутентификация
        int authResult = auth.Authentification.authentificationUser();
        if (authResult != 0) {
            System.out.println("❌ Authentication failed. Exiting.");
            return;
        }
        System.out.println("✅ Authentication successful. Welcome, " + auth.Authentification.getCurrentUser() + "!");

        // 2. Инициализация зависимостей
        NoteRepository noteRepository = new NoteRepositoryImpl();
        CommandReader commandReader = new CommandReader(noteRepository);

        // 3. Основной цикл команд
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nДоступные команды:");
        System.out.println("• create note <name> <text>");
        System.out.println("• notes");
        System.out.println("• remove note <name>");
        System.out.println("• exit\n");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            CommandType result = commandReader.readCommand(input);

            if (result == CommandType.EXIT || input.equals("exit")) {
                System.out.println("👋 Goodbye!");
                break;
            } else if (result == CommandType.UNDEFINED) {
                System.out.println("⚠️ Неизвестная команда. Введите 'exit' для выхода.");
            }
        }
        scanner.close();
    }
}