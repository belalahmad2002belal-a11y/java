package bilal1;

import java.util.ArrayList;
import java.util.Scanner;

public class LogIn {
    static Scanner in = new Scanner(System.in);

    public static boolean logIn() {
        System.out.print("Enter your ID: ");
        String inputId = in.nextLine();

        System.out.print("Enter your password: ");
        String inputPass = in.nextLine();

        ArrayList<String> ids = Library.employeeId();
        ArrayList<String> passwords = Library.employeePassword();

        for (int i = 0; i < ids.size(); i++) {
            if (inputId.equals(ids.get(i)) && inputPass.equals(passwords.get(i))) {
                System.out.println("Login successful. Welcome!");
                return true;
            }
        }

        System.out.println("Incorrect ID or password. Try again.");
        return false;
    }
}
