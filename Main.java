package bilal1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Books books = new Books();

        System.out.println("=== Welcome to Library Management System ===");

        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = LogIn.logIn();
        }

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. View available books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");

            String choice = in.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Available books: " + Books.getArr());
                    break;
                case "2":
                    Member.addBook();
                    break;
                case "3":
                    System.out.println("Exiting the system. Goodbye!");
                    in.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
