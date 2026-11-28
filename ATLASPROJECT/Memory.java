package ATLASPROJECT;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class Memory {

    /**
     * Helper SaveData class
     * 
     */
    public static class SaveData {
        public String name;
        public List<Task> tasks;

        public SaveData(String name, List<Task> tasks) {
            this.name = name;
            this.tasks = tasks;
        }
    }

    private static final String FILE = "atlas_memory.dat";

    public static void save(String name, List<Task> tasks) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(name);
            out.writeObject(new ArrayList<>(tasks));
        } catch (IOException e) {
            System.out.println("Warning: could not save memory (" + e.getMessage() + ")");
        }
    }

    @SuppressWarnings("unchecked")
    public static SaveData load() {
        File f = new File(FILE);
        if (!f.exists()) return null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            String name = (String) in.readObject();
            List<Task> tasks = (List<Task>) in.readObject();
            return new SaveData(name, tasks);
        } catch (Exception e) {
            System.out.println("Warning: memory file unreadable, starting fresh.");
            return null;
        }
    }

    public static void delete() {
        new File(FILE).delete();
    }
}
