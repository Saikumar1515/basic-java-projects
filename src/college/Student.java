package college;

public class Student {

    private final String studentName;
    private final String registrationNumber;

    private final Book[] borrowedBooks = new Book[3];
    private int bookCount = 0;

//    constructor
    public Student(String studentName, String registrationNumber) {
        this.studentName = studentName;
        this.registrationNumber = registrationNumber;
    }

    // Getters
    public int getBookCount() {
        return bookCount;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void getBorrowedBooks(Book books) {
        if (bookCount < 3 ) borrowedBooks[bookCount++] = books;
    }

//    return book by serial Number
    public Book returnBook(int serialNo) {

        for (int i = 0; i < bookCount; i++) {
            if (borrowedBooks[i].getsNo() == serialNo) {
                Book book = borrowedBooks[i];

                for (int j = i; j < bookCount - 1; j++) {
                    borrowedBooks[j] = borrowedBooks[j + 1];
                }
                borrowedBooks[--bookCount] = null;
                return book;
            }
        }
        return null;

    }

    public void showBorrowedBooks  () {
        if (bookCount == 0){
            System.out.println("No borrowed books available");
        }

        System.out.println("S.No\\tBook Name\\tAuthor");
        for(int i = 0; i < bookCount; i++){
            System.out.println(
                    borrowedBooks[i].getsNo() + "\t"
                    +borrowedBooks[i].getBookName() + "\t"
                    +borrowedBooks[i].getBookAuthor());
        }
    }

    // Borrow a book
    public void borrowBook(Book book) {
        if (bookCount < 3 ) borrowedBooks[bookCount++] = book;
    }
}
