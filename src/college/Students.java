package college;

public class Students {

    private Student[] students = new Student[50];
    private int count = 0;

//    Add new student
    public void addStudent(Student student) {

        for(int i = 0; i < count; i++){
            if(students[i].getRegistrationNumber()
                    .equalsIgnoreCase(student.getRegistrationNumber())){
                System.out.println("student with registration no " + student.getRegistrationNumber()
                + " already registered.");
                return;
            }
        }

        if (count < students.length) {
            students[count++] = student;
            System.out.println("student registered successfully.");
        } else  {
            System.out.println("student limit reached.");
        }
    }

    // Show all registered students
    public void showAllStudents() {
        if (count == 0) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("Student Name\tRegistration No ");
        for (int i = 0; i < count; i++) {
            System.out.println(
                    students[i].getStudentName() + "\t\t"
                    +students[i].getRegistrationNumber() + "\t\t"
            );
        }
    }

//    validate student and return index
    public int getStudentIndex(String regNum){
        for(int i = 0; i < count; i++){
            if(students[i].getRegistrationNumber()
                    .equalsIgnoreCase(regNum)){
                return i;
            }
        }
        return -1;
    }

//    check out a book foa a student
    public void checkOutBook(String regNum, int bookSerialNo, Books books){

        int studentIndex = getStudentIndex(regNum);

        if(studentIndex == -1){
            System.out.println("student with registration no " + regNum + " does not exist.");
            return;
        }

        Student student = students[studentIndex];

        if(student.getBookCount() >= 3){
            System.out.println("student cannot borrow more than 3 books.");
            return;
        }

        Book book = books.checkOutBook(bookSerialNo);

        if(book != null){
            student.borrowBook(book);
            System.out.println("Book issued to student.");
        }
    }

//    check in a book from a student.
    public void checkInBook(String regNum, int bookSerialNo, Books books){

        int studentIndex = getStudentIndex(regNum);

        if(studentIndex == -1){
            System.out.println("student not registered.");
            return;
        }

        Student student = students[studentIndex];

        Book book = student.returnBook(bookSerialNo);

        if(book != null){
            books.checkInBook(book);
            System.out.println("book returned successfully.");

        }
    }

}
