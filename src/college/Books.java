package college;

// To add, check-in, check-out,Valid books,Update books

public class Books {

    private final Book[] theBooks = new Book[50];
    private int count;

    private boolean isDuplicate(Book b1, Book b2){
        return b1.getsNo() == b2.getsNo() || b1.getBookName().equalsIgnoreCase(b2.getBookName());
    }

    // Add a new book
    public void addBook(Book book) {
        for (int i = 0; i < count; i++) {
            if (isDuplicate(book, theBooks[i])){
                System.out.println("Book already exists");
                return;
            }
        }
        if (count < theBooks.length) {
            theBooks[count++] = book;
            System.out.println("Book added");
            } else {
                System.out.println("Library is full. Cannot add more books.");
            }
    }

    // Show all books
    public void showAllBooks() {

        if (count == 0) {
            System.out.println("No books available in library.");
            return;
        }

        System.out.println(
                "S.No\tName\t\tAuthor\t\tAvailable Qty\tTotal");

        for (int i = 0; i < count; i++) {
            System.out.println(theBooks[i]);
        }
    }

    // Search book by serial number
    public Book searchBySerialNo(int sNo) {

        for (int i = 0; i < count; i++) {
            if (theBooks[i].getsNo() == sNo) {
                return theBooks[i];
            }
        }
        return null;
    }

    // Search book by author
    public void searchByAuthorName(String bookAuthor) {
        boolean found = false;

        System.out.println("S.No\tName\t\tAuthor\t\tAvailable\tTotal");

        for (int i = 0; i < count; i++) {
            if (theBooks[i].getBookAuthor().equalsIgnoreCase(bookAuthor)){
                System.out.println(
                        theBooks[i]);
                found = true;
            }
        }
        if(!found){
            System.out.println("No books found for author: \" + author");
        }
    }

    // Upgrade total quantity of a book
    public void upgradeBookQty(int sNo, int qty){

        Book book = searchBySerialNo(sNo);

        if(book != null){
            book.setBookQty(book.getBookQty() + qty);
            System.out.println("Book quantity upgraded successfully.");
        }
        System.out.println("book not found.");
        }

// Check if book is available
public boolean isAvailable(int sNo){
    Book book = searchBySerialNo(sNo);
    return book != null && book.isAvailable();
}

    // Check out book

        public Book checkOutBook(int sNo){
            Book book = searchBySerialNo(sNo);

            if(book != null && book.isAvailable()){
                book.decreaseQty();
                System.out.println("Book checked out successfully.");
                return book;
            }
            System.out.println("book is not available. ");
            return null;
        }

    // Check in book

        public void checkInBook(Book book){
        if (book != null){
            book.increaseQty();
            System.out.println("Book check in successfully.");
        }
        }




}
