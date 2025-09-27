package bilal1;

import java.util.ArrayList;

public class Library {
    private static ArrayList<String> emid = new ArrayList<>();
    private static ArrayList<String> empass = new ArrayList<>();

    public static ArrayList<String> employeeId() {
        if (emid.isEmpty()) {
            for (int i = 1; i <= 4; i++) {
                emid.add(String.valueOf(i));
            }
        }
        return emid;
    }

    public static ArrayList<String> employeePassword() {
        if (empass.isEmpty()) {
            for (int i = 1; i <= 4; i++) {
                empass.add(i + "hi@");
            }
        }
        return empass;
    }
}
