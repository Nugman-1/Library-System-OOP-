package bcu.harj05.librarysystem.model;

import bcu.harj05.librarysystem.main.LibraryException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private final List<Book> books = new ArrayList<>();
    
    // TODO: implement constructor here
    //4.1. Add new Patrons (members) to the system.
    public  Patron(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
    // 4.1 create methods to get and set patron atribute
    public int getId(){
        return id;
    }

    public void setId() {
        this.id = id;
    }

    public String getName(String name) {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }



    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void returnBook(Book book) throws LibraryException {
        // TODO: implementation here
    }
    
    public void addBook(Book book) {
        // TODO: implementation here
    }
}
 