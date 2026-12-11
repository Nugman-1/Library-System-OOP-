package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;

    public AddPatron(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here
        // 4.1
    }
}
 