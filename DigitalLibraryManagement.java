import java.util.*;

public class DigitalLibraryManagement {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> books = new ArrayList<>();

    public static void main(String[] args) {
        books.add("Java Programming");
        books.add("Data Structures");
        books.add("Operating Systems");

        menu();
    }

    static void menu() {
        int choice;
        do {
            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    admin();
                    break;
                case 2:
                    user();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (choice != 3);
    }

    static void admin() {
        System.out.print("Enter book name to add: ");
        sc.nextLine();
        String book = sc.nextLine();
        books.add(book);
        System.out.println("Book added successfully!");
    }

    static void user() {
        int choice;
        do {
            System.out.println("\n1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Back");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewBooks();
                    break;
                case 2:
                    issueBook();
                    break;
                case 3:
                    returnBook();
                    break;
            }
        } while (choice != 4);
    }

    static void viewBooks() {
        System.out.println("\nAvailable Books:");
        for (String book : books) {
            System.out.println("- " + book);
        }
    }

    static void issueBook() {
        System.out.print("Enter book name to issue: ");
        sc.nextLine();
        String book = sc.nextLine();

        if (books.remove(book)) {
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available!");
        }
    }

    static void returnBook() {
        System.out.print("Enter book name to return: ");
        sc.nextLine();
        String book = sc.nextLine();
        books.add(book);
        System.out.println("Book returned successfully!");
    }
}