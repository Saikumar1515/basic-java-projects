package college;

import java.util.Scanner;

public class Library {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Books books = new Books();
        Students students = new Students();

        int choice;

        System.out.println("******************** Welcome to the Library ********************");

        do {
            System.out.println("\\n-------------------- MENU --------------------");
            System.out.println("1. Add New Book");
            System.out.println("2. Upgrade Quantity of a Book");
            System.out.println("3. Search a Book");
            System.out.println("4. Show All Books");
            System.out.println("5. Register Student");
            System.out.println("6. Show All Registered Students");
            System.out.println("7. Check Out Book");
            System.out.println("8. Check In Book");
            System.out.println("0. Exit Application");
            System.out.println("----------------------------------------------");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1: {
                    System.out.println("Enter Book SerialNo: ");
                    int bookSerialNo = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter Book Name: ");
                    String bookName = input.nextLine();
                    System.out.println("Enter Book Author: ");
                    String bookAuthor = input.nextLine();
                    System.out.println("Enter Quantity: ");
                    int bookQuantity = input.nextInt();

                    Book book = new Book(bookSerialNo, bookName, bookAuthor, bookQuantity);
                    books.addBook(book);
                    break;
                }

                case 2: {
                    System.out.println("Enter Book SerialNo: ");
                    int bookSerialNo1 = input.nextInt();

                    System.out.println("Enter quantity to add: ");
                    int bookQuantity1 = input.nextInt();

                    books.upgradeBookQty(bookSerialNo1, bookQuantity1);
                    break;
                }

//           Search a Book
                case 3: {
                    System.out.println("1. Search book by Serial Number: ");
                    System.out.println("2. Search book by Author: ");
                    System.out.println("Enter choice: ");

                    int searchChoice = input.nextInt();
                    input.nextLine();

                    if (searchChoice == 1) {
                        System.out.println("Enter Serial Number: ");
                        int sNo = input.nextInt();

                        Book book = books.searchBySerialNo(sNo);
                        if (book != null) {
                            System.out.println("S.No\\tName\\t\\tAuthor\\t\\tAvailable\\tTotal");
                            System.out.println(book);
                        }
                        System.out.println("Book not found");
                    } else if (searchChoice == 2) {
                        System.out.println("Enter Author: ");
                        String bookAuthor = input.nextLine();
                        books.searchByAuthorName(bookAuthor);
                    }
                    break;
                }

//                Show All Books
                case 4: {
                    books.showAllBooks();
                    break;
                }

//                Register Student
                case 5: {
                    System.out.println("Enter Student Name: ");
                    String name = input.nextLine();

                    System.out.println("Enter Registration number: ");
                    String reg = input.nextLine();

                    Student student = new Student(name, reg);
                    students.addStudent(student);
                    break;
                }

//                Show All Registered Students
                case  6: {
                    students.showAllStudents();
                    break;
                }

//                Check Out Book
                case 7: {
                    System.out.println("Enter Student Registration Number: ");
                    String reg = input.nextLine();

                    System.out.println("Enter Book SerialNo: ");
                    int sNo = input.nextInt();

                    students.checkOutBook(reg, sNo, books);
                    break;
                }

//                Check In Book
                case 8: {
                    System.out.println("Enter Student Registration Number: ");
                    String reg = input.nextLine();

                    System.out.println("Enter Book SerialNo: ");
                    int sNo = input.nextInt();

                    students.checkInBook(reg, sNo, books);
                    break;
                }

                case 0: {
                    System.out.println("Exiting application. Goodbye!");
                    break;
                }
                default:
                    System.out.println("Please enter a valid choice (0-8).");
            }
        } while (choice != 0);

        input.close();
    }
}
