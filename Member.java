package bilal1;

import java.util.Scanner;

public class Member {
    static Scanner in = new Scanner(System.in);

    public static void addBook() {
        System.out.print("Please enter book ID to borrow: ");
        String idB = in.nextLine();

        if (Books.getArr().contains(idB)) {
            Books.removeBook(idB);
            System.out.println("Book with ID " + idB + " has been borrowed.");
        } else {
            System.out.println("Book ID not found or already borrowed.");
        }
    }
}
