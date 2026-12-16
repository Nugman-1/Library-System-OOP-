package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;
import java.time.LocalDate;

// Feature 4.5 Implemented by Yuvraj
// Issue a book to a patron and calculate its due date
public class Borrow implements Command {

    private final int patronId;
    private final int bookId;

    public Borrow(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

     @Override // 6.5 check if changes state of db
    public boolean changesState() {
        return true;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);

        if (patron == null) {
            throw new LibraryException("Patron not found.");
        }

        LocalDate dueDate =
                currentDate.plusDays(library.getLoanPeriod());

        patron.borrowBook(book, currentDate, dueDate);

        System.out.println("Book #" + bookId
                + " successfully issued to Patron #" + patronId);

        System.out.println("Due date: " + dueDate);
    }
}