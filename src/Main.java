public class Main {

    public static void main(String[] args) {

        int code = Authentification.authentificationUser();

        if (code == 0) {
            System.out.println("Authentification is true");

        } else System.out.println("Authentification is false");

    }
}



