package bcu.harj05.librarysystem.data;

import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Patron;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
        // 4.8
        try (Scanner sc = new Scanner(new File(RESOURCE))){
            int line_idx = 1;
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int id = Integer.parseInt(properties[0]);
                    String name = properties[1];
                    String phone = properties[2];
                    String email = properties[3]; // 5.2
                    // 7.2 5th field default false in old files
                    boolean deleted = properties.length > 4 && Boolean.parseBoolean(properties[4]);
                    Patron patron = new Patron(id, name, phone, email);
                    patron.setDeleted(deleted);
                    library.addPatron(patron);
                } catch (NumberFormatException ex){
                    throw new LibraryException("Unable to parse patron id" + properties[0]
                    + "on line" + line_idx + "\nError "+ ex);
                }
                line_idx++;
            }
        }
    }
    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
        // 4.8
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Patron patron : library.getPatrons()) {
                out.print(patron.getId() + SEPARATOR);
                out.print(patron.getName() + SEPARATOR);
                out.print(patron.getPhone() + SEPARATOR);
                out.print(patron.getEmail() + SEPARATOR);
                out.print(patron.isDeleted() + SEPARATOR); // 7.2
                out.println();

            }
        }
    }
}
 