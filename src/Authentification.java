import java.util.Scanner;

public class Authentification {

    private static final String LOGIN = "andrey";
    private static final String PASSWORD = "serafishko";

    public static int authentificationUser() {

        int maxRepeat = 2;
        boolean isLoggingSuccess = false;

        while (maxRepeat > 0 && !isLoggingSuccess) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("login: ");
            var login = scanner.nextLine();


            System.out.println("password: ");
            var password = scanner.nextLine();

            if (login.equals(LOGIN) && password.equals(PASSWORD)) {
                isLoggingSuccess = true;
            }
            maxRepeat--;
        }

        if (isLoggingSuccess) {
            return 0;
        } else return 1;


    }
}