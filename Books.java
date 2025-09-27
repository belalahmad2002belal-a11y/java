package bilal1;

import java.util.ArrayList;

public class Books {
    private static ArrayList<String> arr = new ArrayList<>();

    public Books() {
        if (arr.isEmpty()) {
            for (int i = 1; i <= 4; i++) {
                arr.add(String.valueOf(i));
            }
        }
    }

    public static ArrayList<String> getArr() {
        return arr;
    }

    public static void removeBook(String bookId) {
        arr.remove(bookId);
    }
}
