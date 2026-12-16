package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

public class ShowPatron implements Command {
    private final int id;

    public ShowPatron(int id) {
        this.id = id;
    }
    //4.3 Prints one patron's details, followed by the books they have on loan.
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(id);
        System.out.println("Patron #" + patron.getId());
        System.out.println("Name: " + patron.getName());
        System.out.println("Phone: " + patron.getPhone());
        System.out.println("Email: " + patron.getEmail());//5.2

        List<Book> books = patron.getBooks();
        System.out.println("Books borrowed: " + books.size());
        for (Book book : books) {
            System.out.println("\t" + book.getDetailsShort());
        }
    }
}
