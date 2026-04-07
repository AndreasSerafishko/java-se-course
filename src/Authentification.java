package auth;
import java.util.Scanner;

public class Authentification {

    private static final String LOGIN = "andrey";
    private static final String PASSWORD = "serafishko";

    // Поле для хранения текущего пользователя
    private static String currentUser = null;

    public static int authentificationUser() {
        int maxRepeat = 2;
        boolean isLoggingSuccess = false;

        Scanner scanner = new Scanner(System.in);

        while (maxRepeat > 0 && !isLoggingSuccess) {
            System.out.print("login: ");
            var login = scanner.nextLine();

            System.out.print("password: ");
            var password = scanner.nextLine();

            if (login.equals(LOGIN) && password.equals(PASSWORD)) {
                isLoggingSuccess = true;
                currentUser = login; // ✅ Сохраняем текущего пользователя
            } else {
                maxRepeat--;
                if (maxRepeat > 0) {
                    System.out.println("Неверные данные. Осталось попыток: " + maxRepeat);
                }
            }
        }

        return isLoggingSuccess ? 0 : 1;
    }

    // ✅ Метод для получения текущего пользователя
    public static String getCurrentUser() {
        return currentUser;
    }
}