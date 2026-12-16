package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.main.LibraryException;

import java.time.LocalDate;
import java.util.List;

public class ListBooks implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Book> books = library.getBooks();
        int shown = 0;
        for (Book book : books) {
            // 7.1 soft deleted books hidden from books list
            if (book.isDeleted()) {
                continue;
            }
            System.out.println(book.getDetailsShort());
            shown++;
        }
        System.out.println(shown + " book(s)");
    }
}
 