package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;

// 7.2 soft deletes patron using the deleted flag
public class DeletePatron implements Command {

    private final int id;

    public DeletePatron(int id) {
        this.id = id;
    }

    // 6.5 state changes
    @Override
    public boolean changesState() {
        return true;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(id);

        // 7.2 only patrons with no loans can be deleted
        if (!patron.getBooks().isEmpty()) {
            throw new LibraryException("Patron #" + id + " has books on loan and cannot be deleted.");
        }
        // 7.2 already deleted
        if (patron.isDeleted()) {
            throw new LibraryException("Patron #" + id + " is already deleted.");
        }

        patron.setDeleted(true);
        System.out.println("Patron #" + id + " deleted.");
    }
}
