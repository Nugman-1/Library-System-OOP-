package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Loan;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;

public class RenewBook implements Command {
    private final int patronID;
    private final int bookID;

    public RenewBook(int patronID, int bookID) {
        this.patronID = patronID;
        this.bookID = patronID;
    }

     @Override // 6.5 check if changes state of db
    public boolean changesState() {
        return true;
    }

    // 4.7 extends a loan by a set loan period
    // calculated from the current due date plus the library loan period
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronID);
        Book book = library.getBookByID(bookID);
        if (!book.isOnLoan()) {
            throw new LibraryException("Book #" + bookID + " is not on loan.");
        }
        Loan loan = book.getLoan();
        if (loan.getPatron().getId() != patronID) {
            throw new LibraryException("Book #" + bookID + " is on loan to patron #"
                    + loan.getPatron().getId() + ", not #" + patronID + ".");
        }
        // new due date is current due date plus loan period
        LocalDate newDueDate = loan.getDueDate().plusDays(library.getLoanPeriod());
        patron.renewBook(book, newDueDate);
        System.out.println("Book #" + bookID + " renewed. New due date: " + newDueDate);
    }
}

