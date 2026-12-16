package bcu.harj05.librarysystem.model;

import bcu.harj05.librarysystem.main.LibraryException;
import java.util.*;

public class Library {
    
    private final int loanPeriod = 7;
    private final Map<Integer, Patron> patrons = new TreeMap<>();
    private final Map<Integer, Book> books = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }
    // 4.1 4.4 returns all patrons in id order
    // added so AddPatron can pick a UID without replacing a allready present UID
    public List <Patron> getPatrons(){
        List <Patron> out = new ArrayList<>(patrons.values());
        return Collections.unmodifiableList(out);
    }
    public Book getBookByID(int id) throws LibraryException {
        if (!books.containsKey(id)) {
            throw new LibraryException("There is no such book with that ID.");
        }
        return books.get(id);
    }

    public Patron getPatronByID(int id) throws LibraryException {
        // TODO: implementation here
        // 4.3
        if (!patrons.containsKey(id)){
            throw  new LibraryException("There is no such patron with that ID.");
        }
        return patrons.get(id); // change from return null
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    public void addPatron(Patron patron) {
        // TODO: implementation here
        // 4.1 trow exception if a duplicate id is found
        if(patrons.containsKey(patron.getId())){
            throw new IllegalArgumentException("Duplicate patron ID");
        }
        patrons.put(patron.getId(), patron);
    }
}
 