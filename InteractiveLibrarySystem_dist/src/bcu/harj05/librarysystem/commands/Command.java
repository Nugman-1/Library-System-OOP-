package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Library;

import java.time.LocalDate;

public interface Command {

    public static final String HELP_MESSAGE = "Commands:\n"
            + "\tlistbooks                       print all books*\n"
            + "\tlistpatrons                     print all patrons\n"
            + "\taddbook                         add a new book*\n"
            + "\taddpatron                       add a new patron\n"
            + "\tshowbook                        show book details\n"
            + "\tshowpatron                      show patron details\n"
            + "\tborrow                          borrow a book\n"
            + "\trenew                           renew a book\n"
            + "\treturn                          return a book\n"
            + "	deletebook                      soft delete a book\n"
            + "	deletepatron                    soft delete a patron\n"
            + "\tloadgui                         loads the GUI version of the app*\n"
            + "\thelp                            prints this help message*\n"
            + "\texit                            exits the program*";

    
    public  default boolean changesState() { // 6.5
        return false;
    }


    public void execute(Library library, LocalDate currentDate) throws LibraryException;
    
}
 