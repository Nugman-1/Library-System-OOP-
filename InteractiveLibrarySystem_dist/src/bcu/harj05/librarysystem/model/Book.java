package bcu.harj05.librarysystem.model;

import bcu.harj05.librarysystem.main.LibraryException;
import java.time.LocalDate;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publicationYear;

    private Loan loan;

    private boolean deleted = false; // 7.1 flag for soft deletion

    public Book(int id, String title, String author, String publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }
    // 7.1 true if book is soft deleted
    public boolean isDeleted() {
        return  deleted;
    }
    // 7.1 set soft delete flag
    public void  setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public String getDetailsLong() {
        // TODO: implementation here [Done]
         return "Book #" + id
            + "\nTitle: " + title
            + "\nAuthor: " + author
            + "\nPublication Year: " + publicationYear
            + "\nStatus: " + getStatus();
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
    
    public String getStatus() {
        // TODO: implementation here [Done]
        if (isOnLoan()) {
        return "On loan";
    } else {
        return "Available";
    }
    }

    public LocalDate getDueDate() {
        // TODO: implementation here
        // 4.7 book is a available when their is no due date
        if (loan == null) {
            return null;
        }
        return loan.getDueDate();
    }
    
    public void setDueDate(LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
        // 4.7 set books due date
        if (loan == null) {
            throw new LibraryException("this book is not on loan and its due date cant be set");
        }
        loan.setDueDate(dueDate);
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void returnToLibrary() {
        loan = null;
    }
}
