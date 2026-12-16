package bcu.harj05.librarysystem.data;

import bcu.harj05.librarysystem.main.LibraryException;
import bcu.harj05.librarysystem.model.Book;
import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.model.Loan;
import bcu.harj05.librarysystem.model.Patron;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class LoanDataManager implements DataManager {

    public final String RESOURCE = "./resources/data/loans.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
        // 4.8
        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int patronID = Integer.parseInt(properties[0]);
                    int bookID = Integer.parseInt(properties[1]);
                    LocalDate startDate = LocalDate.parse(properties[2]);
                    LocalDate dueDate = LocalDate.parse(properties[3]);

                    Book book = library.getBookByID(bookID);
                    Patron patron = library.getPatronByID(patronID);
                    Loan loan = new Loan(patron, book, startDate, dueDate);

                    book.setLoan(loan);
                    patron.addBook(book);
                } catch (NumberFormatException ex) {
                    throw new LibraryException("unable to pare loan id's" + properties[0]
                            + " and " + properties[1] + " on line " + line_idx + "\nError: " + ex);

                }catch (DateTimeException ex){
                    throw new LibraryException("unable to parse loan date on line "+ line_idx
                            +  "\nError; "+ ex);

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
            for (Book book : library.getBooks()) {
                if (book.isOnLoan()){
                    Loan loan = book.getLoan();
                    out.print(loan.getPatron().getId() + SEPARATOR);
                    out.print(loan.getBook().getId() + SEPARATOR);
                    out.print(loan.getStartDate() + SEPARATOR);
                    out.print(loan.getDueDate() + SEPARATOR);
                    out.println();
                }
            }
        }
    }
}
 