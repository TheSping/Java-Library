package util;

import entity.Book;

import java.io.*;
import java.util.HashMap;

public class DataStorage {
    static final HashMap<String, Book> nullMap = new HashMap<>();

    public static void load() {
        File file = new File("library.dat");
        if (file.exists()) {
            try (ObjectInputStream obj = new ObjectInputStream(new FileInputStream("library.dat"))) {
                tool.map = (HashMap<String, Book>) obj.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            tool.map = nullMap;
        }
    }

    public static void save() {
        try (ObjectOutputStream obj = new ObjectOutputStream(new FileOutputStream("library.dat"))) {
            obj.writeObject(tool.map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
