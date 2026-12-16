package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;

import java.time.LocalDate;

// 7.1 soft deletes book with deleted flag book stays in books file
public class DeleteBook implements Command {

    private final int id;

    public DeleteBook(int id) {
        this.id = id;
    }

    // 6.5 state change save after command
    @Override
    public boolean changesState() {
        return true;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Book book = library.getBookByID(id);

        // 7.1 only books not on loan can be deleted
        if (book.isOnLoan()) {
            throw new LibraryException("Book #" + id + " is on loan and cannot be deleted.");
        }
        // 7.1 already deleted
        if (book.isDeleted()) {
            throw new LibraryException("Book #" + id + " is already deleted.");
        }

        book.setDeleted(true);
        System.out.println("Book #" + id + " deleted.");
    }
}
