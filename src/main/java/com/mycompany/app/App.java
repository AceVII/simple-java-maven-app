package com.mycompany.app;

/**
 * Hello world!
 */
public class App {

    private static final String MESSAGE = "Hello World!";

    public App() {}

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        if (credentialsMatch(username, password)) {
            System.out.println("Login successful");
            System.exit(0);
        } else {
            System.out.println("Invalid username or password");
            System.exit(1);
        }
    }

    public String getMessage() {
        return MESSAGE;
    }

    private static boolean credentialsMatch(String username, String password) {
        String expectedUser = System.getenv("APP_USERNAME");
        String expectedPass = System.getenv("APP_PASSWORD");
        if (expectedUser == null || expectedPass == null) {
            return false;
        }
        return expectedUser.equals(username) && expectedPass.equals(password);
    }
}
