package ATLASPROJECT;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class Memory {

    /**
     * Helper SaveData class
     * Stores a name and a list of tasks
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

    /**
     * Saves the current task list and name to memory
     * 
     * @param name  the name of the user
     * @param tasks the list of tasks to save
     */
    public static void save(String name, List<Task> tasks) {
        try (ObjectOutputStream OutStream = new ObjectOutputStream(new FileOutputStream(FILE))) { // Write to dat file
            OutStream.writeObject(name);
            OutStream.writeObject(new ArrayList<>(tasks));
        } catch (IOException e) {
            System.out.println("Memory could not be saved, BE CAREFUL! (" + e.getMessage() + ")");
        }
    }

    /**
     * Loads the task list and name from memory
     * 
     * @return a SaveData object containing the name and list of tasks, or null if
     *         the file does not exist or is unreadable
     */
    @SuppressWarnings("unchecked")
    public static SaveData load() {
        File f = new File(FILE);
        if (!f.exists()) return null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) { // Read from dat file
            String name = (String) in.readObject();
            List<Task> tasks = (List<Task>) in.readObject();
            return new SaveData(name, tasks);
        } catch (Exception e) {
            System.out.println("Sorry, loading memory failed.");
            return null;
        }
    }

    /**
     * Deletes the memory file
     */
    public static void delete() {
        new File(FILE).delete();
    }
}
