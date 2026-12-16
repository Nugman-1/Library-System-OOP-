package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

public class ListPatrons implements Command {
    // 4.4 Prints every patron in the library one per line then a total
    @Override
    public void execute(Library library, LocalDate currentDate) {
        List<Patron> patrons = library.getPatrons();

        int shown = 0;
        for (Patron patron : patrons) {
            // 7.2 soft deleted patrons hidden from patrons list
            if (patron.isDeleted()) {
                continue;
            }
            System.out.println("Patron #" + patron.getId() + " - " + patron.getName());
            shown++;
        }
        System.out.println(shown + " patron(s)");
    }
}

