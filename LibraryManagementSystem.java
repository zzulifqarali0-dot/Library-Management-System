
import java.util.LinkedList;
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LinkedList<Book> books = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            // ADD BOOK
            if (choice == 1) {

                System.out.print("Enter book name: ");
                String bookName = input.nextLine();

                Book newBook = new Book(bookName);
                books.add(newBook);

                System.out.println("Book added successfully!");

            }

            // VIEW BOOKS
            else if (choice == 2) {

                System.out.println("\nLibrary Books:");

                if (books.isEmpty()) {
                    System.out.println("No books available!");
                }

                for (Book book : books) {

                    System.out.println("Name: " + book.name);

                    if (book.issued) {
                        System.out.println("Status: Issued");
                        System.out.println("Student: " + book.studentName);
                    } else {
                        System.out.println("Status: Available");
                    }
                }
            }

            // SEARCH BOOK
            else if (choice == 3) {

                System.out.print("Enter book name to search: ");
                String searchName = input.nextLine();

                boolean found = false;

                for (Book book : books) {

                    if (book.name.equalsIgnoreCase(searchName)) {
                        System.out.println("Book found!");
                        System.out.println("Name: " + book.name);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }
            }

            // DELETE BOOK
            else if (choice == 4) {

                System.out.print("Enter book name to delete: ");
                String deleteName = input.nextLine();

                boolean found = false;

                for (int i = 0; i < books.size(); i++) {

                    Book book = books.get(i);

                    if (book.name.equalsIgnoreCase(deleteName)) {

                        found = true;

                        if (book.issued) {
                            System.out.println("Cannot delete! Book is issued.");
                        } else {
                            books.remove(i);
                            System.out.println("Book deleted successfully!");
                        }

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }
            }

            // ISSUE BOOK
            else if (choice == 5) {

                System.out.print("Enter book name: ");
                String issueName = input.nextLine();

                System.out.print("Enter student name: ");
                String studentName = input.nextLine();

                boolean found = false;

                for (Book book : books) {

                    if (book.name.equalsIgnoreCase(issueName)) {

                        found = true;

                        if (!book.issued) {

                            book.issued = true;
                            book.studentName = studentName;

                            System.out.println("Book issued successfully!");

                        } else {
                            System.out.println("Book is already issued!");
                        }

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }
            }

            // RETURN BOOK
            else if (choice == 6) {

                System.out.print("Enter book name to return: ");
                String returnName = input.nextLine();

                boolean found = false;

                for (Book book : books) {

                    if (book.name.equalsIgnoreCase(returnName)) {

                        found = true;

                        if (book.issued) {

                            book.issued = false;
                            book.studentName = "";

                            System.out.println("Book returned successfully!");

                        } else {
                            System.out.println("This book is not issued!");
                        }

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }
            }

            // EXIT
            else if (choice == 7) {

                System.out.println("Thank you!");

            }

            else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        input.close();
    }
}
