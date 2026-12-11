package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

public class ListPatrons implements Command {
    //4.4Prints every patron in the library, one per line, then a total.
    @Override
    public void execute(Library library, LocalDate currentDate) {
        List<Patron> patrons = library.getPatrons();

        for (Patron patron : patrons) {
            System.out.println("Patron #" + patron.getId() + " - " + patron.getName());
        }
        System.out.println(patrons.size() + " patron(s)");
    }
}

