package bcu.harj05.librarysystem.data;

import bcu.harj05.librarysystem.model.Library;
import bcu.harj05.librarysystem.main.LibraryException;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.io.File;
import java.util.Map;

public class LibraryData {
    
    private static final List<DataManager> dataManagers = new ArrayList<>();
    
    // runs only once when the object gets loaded to memory
    static {
        dataManagers.add(new BookDataManager());
        
        /* Uncomment the two lines below when the implementation of their 
        loadData() and storeData() methods is complete */
        dataManagers.add(new PatronDataManager());
        dataManagers.add(new LoanDataManager());
    }
    
    public static Library load() throws LibraryException, IOException {

        Library library = new Library();
        for (DataManager dm : dataManagers) {
            dm.loadData(library);
        }
        return library;
    }

    public static void store(Library library) throws IOException { // 6.5
        //for (DataManager dm : dataManagers) {
            //dm.storeData(library);
        //}
        File dir = new File("./resources/data"); // 6.5 creates a snapshos so if an issue occours it will fall back to the backup
        Map<File, byte[]> backup = new LinkedHashMap<>();
        File[] files = dir.listFiles();
        if (files != null){
            for (File f : files){
                if(f.isFile()) {
                    backup.put(f, Files.readAllBytes(f.toPath()));
                }
            }
        }
        try {
            for (DataManager dm : dataManagers) {
                dm.storeData(library);
            }
        } catch (IOException ex) {
            for (Map.Entry<File, byte[]> entry : backup.entrySet()){
                try {
                    Files.write(entry.getKey().toPath(), entry.getValue());
                } catch (IOException ignored) {}
            }
            throw ex;
        }
    }
}
 