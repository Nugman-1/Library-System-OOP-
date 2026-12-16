package bcu.harj05.librarysystem.model;

import bcu.harj05.librarysystem.main.LibraryException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private String email; // 5.2 adding email atribute
    private boolean deleted = false; // 7.2 soft delete flag
    private final List<Book> books = new ArrayList<>();
    
    // TODO: implement constructor here
    // 4.1 Add new Patrons members to the system
    public  Patron(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email; // 5.2 adding email atribute

    }



    // 4.1 create methods to get and set patron atribute
    public int getId(){
        return id;
    }

    public void setId() {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public  String getEmail(){
        return email;
    }

    public void  setEmail(String email) {
        this.email = email;
    }

    // 7.2 true if patron is soft deleted
    public boolean isDeleted() {
        return deleted;
    }

    // 7.2 set soft delete flag
    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    // 4.3 Used by Show patron to list loans owned by patron
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public void borrowBook(Book book, LocalDate dueDate)
        throws LibraryException {
    borrowBook(book, LocalDate.now(), dueDate);
}

    public void borrowBook(Book book, LocalDate startDate,
// TODO: implementation here [Done]
        LocalDate dueDate) throws LibraryException {

    if (book.isOnLoan()) {
        throw new LibraryException("This book is already on loan.");
    }

    Loan loan = new Loan(this, book, startDate, dueDate);

    book.setLoan(loan);
    addBook(book);
}

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void returnBook(Book book) throws LibraryException {
    // TODO: implementation here [Done]

    if (!book.isOnLoan()) {
        throw new LibraryException("This book is not on loan.");
    }

    if (book.getLoan().getPatron() != this) {
        throw new LibraryException(
                "This book was not borrowed by this patron.");
    }

    if (!books.contains(book)) {
        throw new LibraryException(
                "Book not found in patron's borrowed books.");
    }

    book.returnToLibrary();
    books.remove(book);
}
    
    public void addBook(Book book) {
        // TODO: implementation here [Done]
    if (!books.contains(book)) {
        books.add(book);
    }
}
}
 