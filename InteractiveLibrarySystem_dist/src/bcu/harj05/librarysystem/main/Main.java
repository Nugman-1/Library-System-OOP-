package bcu.harj05.librarysystem.main;

import bcu.harj05.librarysystem.data.LibraryData;
import bcu.harj05.librarysystem.commands.Command;
import bcu.harj05.librarysystem.model.Library;

import java.io.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) throws IOException, LibraryException {
        
        Library library = LibraryData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Library system");
        System.out.println("Enter 'help' to see a list of available commands.");
        while (true) {
            System.out.print("> ");
            String line = br.readLine();
            if (line.equals("exit")) {
                break;
            }

            try {
                Command command = CommandParser.parse(line);
                
                if (command.changesState()) {
                    Library rollback = LibraryData.load();
                    command.execute(library, LocalDate.now());
                    try {
                        LibraryData.store(library);
                    }catch (IOException ex) {
                        library = rollback;
                        System.out.println("Error: cant save changes to disk " + ex.getMessage() +
                                "rollback has occurred ");
                    }
                }else {
                    command.execute(library, LocalDate.now());
                }
            } catch (LibraryException ex) {
                System.out.println(ex.getMessage());
            }
        }
        try {
            LibraryData.store(library);
        }catch (IOException ex) {
            System.out.println("Error: cant save data on exit " +ex.getMessage());
        }
        System.exit(0);
    }
}
 