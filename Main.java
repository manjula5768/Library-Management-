import java.util.*;
class Book implements Comparable<Book> {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private int NumberOfCopies;
    public Book(String bookId, String title, String author,
                String category, int publicationYear, int NumberOfCopies){

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publicationYear =publicationYear;
        this.NumberOfCopies = NumberOfCopies;
    }
    public String getBookId() {
        return bookId;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getCategory() {
        return category;
    }
    public int getPublicationYear() {
        return publicationYear;
    }
    public int getNumberOfCopies() {
        return NumberOfCopies;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    public void setNumberOfCopies(int NumberOfCopies) {
        this.NumberOfCopies = NumberOfCopies;
    }
    @Override
    public int compareTo(Book other){
        int titleCompare =
                this.title.compareToIgnoreCase(other.title);
        if (titleCompare != 0)
            return titleCompare;
        return this.author.compareToIgnoreCase(other.author);
    }
    @Override
    public boolean equals(Object obj){
        if (this==obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Book book = (Book) obj;
        return Objects.equals(bookId, book.bookId);
    }
    @Override
    public int hashCode(){
        return Objects.hash(bookId);
    }
    @Override
    public String toString(){
        return String.format("%-6s %-25s %-20s %-15s %-5d %-3d",bookId,title,author,category,publicationYear,NumberOfCopies);
    }
}




 class Student {
    private String studentId;
    private String studentName;
    private String department;
    public Student(String studentId,String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }
public String getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public String getDepartment() {
        return department;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    @Override
    public String toString() {
        return String.format("%-6s %-20s %-10s",studentId,studentName,department);
    }
}



class BookTitleComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        int result = b1.getTitle().compareToIgnoreCase(b2.getTitle());
        if (result != 0)
            return result;
        return b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
    }
}



class BookAuthorComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        int result = b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
        if (result != 0)
            return result;
        return b1.getTitle().compareToIgnoreCase(b2.getTitle());
    }
}



class BookYearComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        return Integer.compare( b1.getPublicationYear(),b2.getPublicationYear());
    }
}



class BookCopiesComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2){
        return Integer.compare(b1.getNumberOfCopies(),b2.getNumberOfCopies());
    }
}


class Library {
    private HashMap<String, Book> books;
    private LinkedHashMap<String, Student> students;
    private LinkedHashSet<String> categories;
    private HashMap<String, HashSet<String>> borrowedBooks;
    private HashMap<String, Integer> borrowCount;
    private ArrayDeque<Book> recentReturns;
    private static final int MAX_RECENT_RETURNS = 10;
    public Library(){
        books = new HashMap<>();
        students = new LinkedHashMap<>();
        categories = new LinkedHashSet<>();
        borrowedBooks = new HashMap<>();
        borrowCount = new HashMap<>();
        recentReturns = new ArrayDeque<>();
    }
    public void addBook(Book book) {
        if (books.containsKey(book.getBookId())) {
            System.out.println("Book already exists.");
            return;
        }
        books.put(book.getBookId(), book);
        categories.add(book.getCategory());
        System.out.println("Book Added Successfully.");
    }
    public Book searchBook(String bookId) {

        return books.get(bookId);
    }
    public void updateBook(String bookId,
                           String title,
                           String author,
                           String category,
                           int year,
                           int copies) {

        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Book Not Found.");
            return;
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setPublicationYear(year);
        book.setNumberOfCopies(copies);
        categories.add(category);
        System.out.println("Book Updated Successfully.");
    }
    public void removeBook(String bookId) {
        Book removed = books.remove(bookId);
        if (removed == null){
            System.out.println("Book Not Found.");
        } else {

            System.out.println("Book Removed Successfully.");
        }
    }
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }
        System.out.printf("%-6s %-25s %-20s %-15s %-6s %-6s%n",
                "ID", "Title", "Author", "Category", "Year", "Copy");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    public void addStudent(Student student) {
        if (students.containsKey(student.getStudentId())) {
            System.out.println("Student already exists.");
            return;
        }
        students.put(student.getStudentId(), student);
        System.out.println("Student Added Successfully.");
    }
    public Student searchStudent(String studentId) {
        return students.get(studentId);
    }
    public void updateStudent(String studentId,String name,String department) {
        Student student = students.get(studentId);
        if (student == null) {
            System.out.println("Student Not Found.");
            return;
        }

        student.setStudentName(name);

        student.setDepartment(department);

        System.out.println("Student Updated Successfully.");
    }

    public void removeStudent(String studentId) {

        Student removed = students.remove(studentId);
        borrowedBooks.remove(studentId);
        if (removed == null) {
            System.out.println("Student Not Found.");
        } else {
            System.out.println("Student Removed Successfully.");
        }
    }
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }
        System.out.printf("%-6s %-20s %-10s%n",
                "ID", "Name", "Dept");
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }
public void borrowBook(String studentId, String bookId) {
    Student student = students.get(studentId);
    Book book = books.get(bookId);
    if (student == null) {
        System.out.println("Student Not Found.");
        return;
    }
    if (book == null) {
        System.out.println("Book Not Found.");
        return;
    }
    if (book.getNumberOfCopies() <= 0) {
        System.out.println("No Copies Available.");
        return;
    }
    HashSet<String> borrowed =borrowedBooks.computeIfAbsent(studentId,k -> new HashSet<>());
    if (borrowed.contains(bookId)) {
        System.out.println("Book Already Borrowed.");
        return;
    }
    borrowed.add(bookId);
    book.setNumberOfCopies(book.getNumberOfCopies() - 1);
    borrowCount.put(bookId,
            borrowCount.getOrDefault(bookId, 0) + 1);
    System.out.println("Book Borrowed Successfully.");
}
public boolean hasBorrowedBook(String studentId,
                               String bookId) {
    HashSet<String> borrowed =
            borrowedBooks.get(studentId);
    if (borrowed == null)
        return false;
    return borrowed.contains(bookId);
}
public void displayBorrowedBooks(String studentId){
    HashSet<String> borrowed =
            borrowedBooks.get(studentId);
    if (borrowed == null || borrowed.isEmpty()) {
        System.out.println("No Books Borrowed.");
        return;
    }
    System.out.println("Borrowed Books:");
    for (String bookId : borrowed) {
        Book book = books.get(bookId);
        if (book != null) {
            System.out.println(book);
        }
    }
}
public void displayCategories() {
    if (categories.isEmpty()) {
        System.out.println("No Categories.");
        return;
    }
    System.out.println("Categories:");
    for (String category : categories) {
        System.out.println(category);
    }
}

public void displayRecentReturns() {
    if (recentReturns.isEmpty()) {
        System.out.println("No Recent Returns.");
        return;
    }
    System.out.println("Recent Returns:");
    for (Book book : recentReturns) {
        System.out.println(book);
    }
}
public void viewMostRecentReturn() {
    if (recentReturns.isEmpty()) {
        System.out.println("No Recent Returns.");
        return;
    }
    System.out.println(recentReturns.peek());
}
 public void removeMostRecentReturn() {
    if (recentReturns.isEmpty()) {
        System.out.println("No Recent Returns.");
        return;
    }
    Book removed = recentReturns.pop();
    System.out.println("Removed:"+removed);
}
public void returnBook(String studentId, String bookId) {

    HashSet<String> borrowed = borrowedBooks.get(studentId);

    if (borrowed == null || !borrowed.contains(bookId)) {
        System.out.println("Book was not borrowed.");
        return;
    }

    borrowed.remove(bookId);

    Book book = books.get(bookId);

    if (book != null) {

        book.setNumberOfCopies(book.getNumberOfCopies() + 1);

        recentReturns.push(book);

        if (recentReturns.size() > MAX_RECENT_RETURNS) {
            recentReturns.removeLast();
        }
    }

    System.out.println("Book Returned Successfully.");
}
public void searchByTitle(String title) {

    boolean found = false;

    for (Book book : books.values()) {

        if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
            System.out.println(book);
            found = true;
        }
    }

    if (!found)
        System.out.println("No Books Found.");
}
public void searchByAuthor(String author) {

    boolean found = false;

    for (Book book : books.values()) {

        if (book.getAuthor().equalsIgnoreCase(author)) {
            System.out.println(book);
            found = true;
        }
    }

    if (!found)
        System.out.println("No Books Found.");
}

public void searchByCategory(String category) {

    boolean found = false;

    for (Book book : books.values()) {

        if (book.getCategory().equalsIgnoreCase(category)) {
            System.out.println(book);
            found = true;
        }
    }

    if (!found)
        System.out.println("No Books Found.");
}
public void sortByTitle() {

    List<Book> list = new ArrayList<>(books.values());

    Collections.sort(list, new BookTitleComparator());

    for (Book book : list)
        System.out.println(book);
}

public void sortByAuthor() {

    List<Book> list = new ArrayList<>(books.values());

    Collections.sort(list, new BookAuthorComparator());

    for (Book book : list)
        System.out.println(book);
}


public void sortByYear() {
    List<Book> list = new ArrayList<>(books.values());
    Collections.sort(list, new BookYearComparator());

    for (Book book : list)
        System.out.println(book);
}
public void sortByCopies() {

    List<Book> list = new ArrayList<>(books.values());

    Collections.sort(list, new BookCopiesComparator());

    for (Book book : list)
        System.out.println(book);
}

public void displayBorrowStatistics() {

    if (borrowCount.isEmpty()) {
        System.out.println("No Borrow History.");
        return;
    }

    for (Map.Entry<String, Integer> entry : borrowCount.entrySet()) {

        System.out.println(entry.getKey() + " -> " + entry.getValue());
    }
}
public void mostBorrowedBooks() {

    if (borrowCount.isEmpty()) {
        System.out.println("No Borrow History.");
        return;
    }

    int max = Collections.max(borrowCount.values());

    for (Map.Entry<String, Integer> entry : borrowCount.entrySet()) {

        if (entry.getValue() == max) {

            System.out.println(books.get(entry.getKey()) +
                    " Borrow Count = " + max);
        }
    }
}
}




class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n LIBRARY MANAGEMENT SYSTEM");
	    System.out.println("----------------------------");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Add Student");
            System.out.println("7. Display Students");
            System.out.println("8. Borrow Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Borrowed Books");
            System.out.println("11. Display Categories");
            System.out.println("12. Search By Title");
            System.out.println("13. Search By Author");
            System.out.println("14. Search By Category");
            System.out.println("15. Sort By Title");
            System.out.println("16. Sort By Author");
            System.out.println("17. Sort By Year");
            System.out.println("18. Sort By Copies");
            System.out.println("19. Borrow Statistics");
            System.out.println("20. Most Borrowed Books");
            System.out.println("21. Display Recent Returns");
            System.out.println("22. View Most Recent Return");
	    System.out.println("23.Exit");
           
            System.out.print("\nEnter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book ID : ");
                    String id = sc.nextLine();
                    System.out.print("Title : ");
                    String title = sc.nextLine();
                    System.out.print("Author : ");
                    String author = sc.nextLine();
                    System.out.print("Category : ");
                    String category = sc.nextLine();
                    System.out.print("Publication Year : ");
                    int year = sc.nextInt();
                    System.out.print("Number Of Copies : ");
                    int copies = sc.nextInt();
                    library.addBook(
                            new Book(id, title, author,
                                    category, year, copies));
                    break;
                case 2:

                    library.displayBooks();
                    break;
                case 3:

                    System.out.print("Enter Book ID : ");
                    library.searchBook(sc.nextLine());

                    break;

                case 4:

                    System.out.print("Book ID : ");
                    id = sc.nextLine();

                    System.out.print("New Title : ");
                    title = sc.nextLine();

                    System.out.print("New Author : ");
                    author = sc.nextLine();

                    System.out.print("New Category : ");
                    category = sc.nextLine();

                    System.out.print("New Year : ");
                    year = sc.nextInt();

                    System.out.print("New Copies : ");
                    copies = sc.nextInt();

                    library.updateBook(id, title, author,
                            category, year, copies);

                    break;

                case 5:

                    System.out.print("Book ID : ");
                    library.removeBook(sc.nextLine());

                    break;

                case 6:

                    System.out.print("Student ID : ");
                    String sid = sc.nextLine();

                    System.out.print("Student Name : ");
                    String name = sc.nextLine();

                    System.out.print("Department : ");
                    String dept = sc.nextLine();

                    library.addStudent(
                            new Student(sid, name, dept));

                    break;

                case 7:

                    library.displayStudents();
                    break;

                case 8:

                    System.out.print("Student ID : ");
                    sid = sc.nextLine();

                    System.out.print("Book ID : ");
                    id = sc.nextLine();

                    library.borrowBook(sid, id);

                    break;

               /*  case 9:

                    System.out.print("Student ID : ");
                    sid = sc.nextLine();

                    System.out.print("Book ID : ");
                    id = sc.nextLine();

                    library.returnBook(sid, id);

                    break;*/

                case 10:

                    System.out.print("Student ID : ");
                    library.displayBorrowedBooks(sc.nextLine());

                    break;

                case 11:

                    library.displayCategories();
                    break;

                case 12:

                    System.out.print("Enter Title : ");
                    library.searchByTitle(sc.nextLine());

                    break;

                case 13:

                    System.out.print("Enter Author : ");
                    library.searchByAuthor(sc.nextLine());

                    break;

                case 14:

                    System.out.print("Enter Category : ");
                    library.searchByCategory(sc.nextLine());

                    break;

                case 15:

                    library.sortByTitle();
                    break;

                case 16:

                    library.sortByAuthor();
                    break;

                case 17:

                    library.sortByYear();
                    break;

                case 18:

                    library.sortByCopies();
                    break;

                case 19:

                    library.displayBorrowStatistics();
                    break;

                case 20:

                    library.mostBorrowedBooks();
                    break;

                case 21:

                    library.displayRecentReturns();
                    break;

                case 22:

                    library.viewMostRecentReturn();
                    break;
		case 23:
			System.out.println("Thank you");
			break;
                                
                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 24);

        sc.close();
    }
}
