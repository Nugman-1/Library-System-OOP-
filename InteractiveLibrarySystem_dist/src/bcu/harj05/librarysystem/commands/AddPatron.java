package bcu.harj05.librarysystem.commands;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Patron;

import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;
    private final String email; // 5.2 adding email

    public AddPatron(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email; // 5.2 adding email
    }

     @Override // 6.5 check if changes state of db
    public boolean changesState() {
        return true;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here
        // 4.1 find Highest ID In use so a new patron get a UID
        int maxID = 0;
        for (Patron patron : library.getPatrons()) {
            if (patron.getId() > maxID) {
                maxID = patron.getId();
            }
        }
        Patron patron = new Patron(maxID + 1, name, phone, email);
        library.addPatron(patron);
        System.out.println("Patron ID:" + patron.getId() + "added Successfully"); // confirmation message
    }
}
 