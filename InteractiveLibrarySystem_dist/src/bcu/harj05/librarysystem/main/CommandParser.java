package bcu.harj05.librarysystem.main;

import bcu.harj05.librarysystem.commands.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class CommandParser {
    
    public static Command parse(String line) throws IOException, LibraryException {
        try {
            String[] parts = line.split(" ", 3);
            String cmd = parts[0];

            // TODO: Link your implemented features to commands here 
            if (cmd.equals("addbook")) {
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Title: ");
                String title = br.readLine();
                System.out.print("Author: ");
                String author = br.readLine();
                System.out.print("Publication Year: ");
                String publicationYear = br.readLine();
                
                return new AddBook(title, author, publicationYear);
            } else if (cmd.equals("addpatron")) {
                // 4.1 Add patron
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Name: ");
                String name = br.readLine();
                System.out.print("Phone Number:" );
                String PhoneNumber = br.readLine();
                // 5.2 adding email
                System.out.print("Email; ");
                String email = br.readLine();

                return  new AddPatron(name, PhoneNumber, email);
            } else if (cmd.equals("loadgui")) {
                return new LoadGUI();
            } else if (parts.length == 1) {
                if (line.equals("listbooks")) {
                    return new ListBooks();
                } else if (line.equals("listpatrons")) {
                     // 4.4 list all patrons in the library Database
                    return new ListPatrons();
                } else if (line.equals("help")) {
                    return new Help();
                }
            } else if (parts.length == 2) {
                int id = Integer.parseInt(parts[1]);

                // Feature 4.2 Implemented by Yuvraj
                if (cmd.equals("showbook")) {
                    return new ShowBook(id);
                } else if (cmd.equals("showpatron")) {
                    // 4.3 list the patron and their loaned books
                    return new ShowPatron(id);
                } else if (cmd.equals("deletebook")) {
                    // 7.1 soft delete book
                    return new DeleteBook(id);
                } else if (cmd.equals("deletepatron")) {
                    // 7.2 soft delete patron
                    return new DeletePatron(id);
                }
            } else if (parts.length == 3) {
                int patronID = Integer.parseInt(parts[1]);
                int bookID = Integer.parseInt(parts[2]);

                if (cmd.equals("borrow")) {
                    return new Borrow(patronID, bookID);
                } else if (cmd.equals("renew")) {
                    // 4.7 renew a patrons loan
                    return new RenewBook(patronID, bookID);
                } else if (cmd.equals("return")) {
                    // Feature 4.6 Implemented by Yuvraj
                  return new Return(patronID, bookID);
                }
            }
        } catch (NumberFormatException ex) {

        }

        throw new LibraryException("Invalid command.");
    }
}
