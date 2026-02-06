package college;

public class Book {

    private final int bookSerialNo;
    private final String bookName;
    private final String bookAuthor;
    private int bookQty;
    private int bookQtyCopy;

    // Method
    // To add book details


    public Book(int bookSerialNo, String bookName, String bookAuthor, int bookQty) {
        this.bookSerialNo = bookSerialNo;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.bookQty = bookQty;
        this.bookQtyCopy = bookQty;
    }





    public String getBookAuthor() {
        return bookAuthor;
    }

    public String getBookName() {
        return bookName;
    }

    public int getBookQty() {
        return bookQty;
    }

    public int getBookQtyCopy() {
        return bookQtyCopy;
    }

    public int getsNo() {
        return bookSerialNo;
    }

    public boolean isAvailable() {
        return bookQtyCopy > 0;
    }

    public void decreaseQty() {
        if (bookQtyCopy > 0) {
            bookQtyCopy--;
        }
    }

    public void increaseQty() {
        if (bookQtyCopy < bookQty) {
            bookQtyCopy++;
        }
    }


    @Override
    public String toString() {
        return "Book{" +
                "bookAuthor='" + bookAuthor + '\'' +
                ", sNo=" + bookSerialNo +
                ", bookName='" + bookName + '\'' +
                ", bookQty=" + bookQty +
                ", bookQtyCopy=" + bookQtyCopy +
                '}';
    }

    public void setBookQty(int i) {
        this.bookQty = i;
    }
}
