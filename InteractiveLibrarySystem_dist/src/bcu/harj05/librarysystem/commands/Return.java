package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;
import java.time.LocalDate;

// Feature 4.6 Implemented by Yuvraj
// Process the return of a borrowed book
public class Return implements Command {

    private final int patronId;
    private final int bookId;

    public Return(int patronId, int bookId) {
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

        patron.returnBook(book);

        System.out.println("Book #" + bookId
                + " successfully returned by Patron #" + patronId);
    }
}