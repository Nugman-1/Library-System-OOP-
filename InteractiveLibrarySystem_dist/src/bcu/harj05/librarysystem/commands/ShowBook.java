package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import java.time.LocalDate;

public class ShowBook implements Command {

    private final int bookId;

    public ShowBook(int bookId) {
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Book book = library.getBookByID(bookId);
        System.out.println(book.getDetailsLong());
    }
}