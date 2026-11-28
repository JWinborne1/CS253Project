package ATLASPROJECT;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.time.Year;
import java.time.LocalDate;
import java.util.function.Predicate;

@SuppressWarnings("unused")
public class ATLAS{
    

    private static ArrayRankedSequence<Task> taskList = new ArrayRankedSequence<>();
    private static String name = null;
    public static void main(String[] args) {
  
        initializeMemory();
        startUpSequence();
       
        
    }

    // Main Menu

    /**
     * Starts the interface for ATLAS
     */
    private static void startUpSequence() {
        // Opening Dialogue
        System.out.println("Starting up A.T.L.A.S...");
        Scanner scanner = new Scanner(System.in);
        if(name == null){
            System.out.print("Hello New User, What should I call you?: ");
            name = scanner.nextLine();
            if(name.equals("admin")){
                System.out.println("Adding Tasks for Testing...");
                testTask();
            }
            saveMemory();
            System.out.println("Hello " + name + ", How may I assist a wonderful person like you today! \nMy name is A.T.L.A.S\n Your personal assistantnt trying to limit academic suffering");
        }else{
            System.out.println("Welcome back, " + name + ", are you ready to complete your tasks today?");
        }
        
        // Start of Main Menu Options
        int choice;
        do {
            choice = ATLASMenu(scanner);
            switch (choice) {
                // Adding Task
                case 1:
                    taskGenerator(scanner);
                    break;

                // Viewing Recommended Tasks
                case 2:
                    System.out.println("How mnay recommended tasks would you like to see?:");
                    int n = scanner.nextInt();
                    recommendedTasks(n);
                    break;

                // Viewing All Tasks
                case 3:
                    System.out.println("Here are all of your tasks, Try to get some done would ya:");
                    orderTasksByFilter(Comparator.comparing(Task::getID));
                    listAllTasks();
                    if(taskList.isEmpty()) break;

                    // Manipulating Tasks
                    System.out.println("\nWould you like to sort or edit tasks? \n1. Return to Main Menu \n2. Edit a Task \n3. Sort Tasks \n0. Quit");
                    choice = scanner.nextInt();
                    switch(choice){
                        // Return to Main Menu
                        case 1:
                            System.out.println("Returning to Main Menu...");
                            break;

                        // Edit a Task
                        case 2:
                            int taskID = chooseTask(scanner);
                            if(taskID == 0) break;
                                Task taskToEdit = null;
                            for(int i = 0; i < taskList.getSize(); i++){
                                Task task = taskList.elementAtRank(i);
                                if(task.getID() == taskID){
                                    taskToEdit = task;
                                    break;
                                }
                            }
                            if(taskToEdit != null){
                                System.out.println("Here is the task you are editing:\n" + taskToEdit.toString() + "\n");
                                editTask(taskToEdit, scanner);
                            } else {
                                System.out.println("Sorry, but the task with ID: " + taskID + " was not found.");
                            }
                            break;

                        // Sort Tasks
                        case 3:
                            filterToSort(scanner);
                            break;

                        // Quit
                        case 0:
                            System.out.println("Quitting... Come back soon!");
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                    break;

                // Viewing Completed Tasks
                case 4:
                    System.out.println("4. View Completed Tasks");
                    if(!listTasksByFilter(Task::isCompleted, Comparator.comparing(Task::isCompleted))) System.out.println("You have completed no tasks!, GET TO WORK!");
                    break;

                // Quitting
                case 0:
                    System.out.println("Quitting... See you again soon!");
                    break;

                // Resetting and Clearing
                case 9:
                    reset();
                    saveMemory();
                    break;
                default:
                    System.out.println("Invalid menu option.");
                    
            }
            System.out.println();
        } while (choice != 0 && choice != 9);

        scanner.close();
        }

    /**
     * Gives the options for the main menu 
     * 
     * @param scanner Scanner object for user input
     * @return the user's choice as an integer
     */
    private static int ATLASMenu(Scanner scanner) {
        System.out.println("\nA.T.L.A.S. Menu");
        System.out.println("1. Add New Task");
        System.out.println("2. View Top Recommended Tasks");
        System.out.println("3. View All Tasks");
        System.out.println("4. View Completed Tasks");
        System.out.println("0. Shutdown A.T.L.A.S");
        System.out.println("9. Reset and Clear");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    // Creating tasks and manipulation

    /**
     * Generates a new task and adds it to the task list using user prompts
     * 
     * @param scanner Scanner object for user input
     */
    private static void taskGenerator(Scanner scanner){
        System.out.println("Adding a new task for you...");
        System.out.print("Please Enter the task name: ");
        String taskName = scanner.nextLine();
        String dueDate = "";
        do{ // Valid Date Check
            System.out.print("Enter due date (YYYYMMDD): ");
            dueDate = scanner.next();    
            if(!checkValidDate(dueDate)) System.out.println("Sorry, that is not a valid date...\nEnter Another");
            }while(!checkValidDate(dueDate));
                    
        System.out.print("How important would you say this task is? (1 High, 5 Low): ");
        int priority = scanner.nextInt();
        Task newTask = createTask(taskName, dueDate, priority);
        taskList.add(newTask);
        saveMemory();
        System.out.println("Task has been added... Get it done!\n" + newTask.toString());
    }

    /**
     * Prompts the user to choose a task from the list
     * 
     * @param scanner Scanner object for user input
     * @return The ID integer of the chosen task
     */
    private static int chooseTask(Scanner scanner){
        System.out.print("Enter the ID of the task you want to choose (0 to cancel): ");
        int taskID = scanner.nextInt();
        scanner.nextLine();
        return taskID;
    }

    /**
     * Prompts the user with options to edit a task
     * 
     * @param scanner Scanner object for user input
     * @return the user's choice as an integer
     */
    private static int editTaskPrompt(Scanner scanner){
        System.out.println("1. Return to Main Menu");
        System.out.println("2. Edit Task Name");
        System.out.println("3. Edit Due Date");
        System.out.println("4. Edit Priority");
        System.out.println("5. Mark as Completed");
        System.out.println("6. Mark as Incomplete");
        System.out.println("7. Delete Task");
        System.out.println("0. Quit");   
        System.out.print("Choose an Edit: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    /**
     * Prompts the user with options to edit a task and performs the chosen action
     * 
     * @param task the task to be edited
     * @param scanner Scanner object for user input
     */
    private static void editTask(Task task, Scanner scanner){
        int choice;
        do{
            choice = editTaskPrompt(scanner);
            switch(choice){
                // Return to Main Menu
                case 1:
                    System.out.println("Returning to Main Menu...");
                    break;

                // Edit Task Name
                case 2:
                    System.out.print("Enter new task name: ");
                    String newName = scanner.nextLine();
                    task.setName(newName);
                    saveMemory();
                    System.out.println("Task name updated successfully!");
                    break;

                // Edit Due Date
                case 3:
                    String newDueDate;
                    do{
                        System.out.print("Enter new due date (YYYYMMDD): ");
                        newDueDate = scanner.nextLine();
                        if(!checkValidDate(newDueDate)) System.out.println("Sorry, that is not a valid date...\nEnter Another");
                    }while(!checkValidDate(newDueDate));
                    task.setDueDate(newDueDate);
                    saveMemory();
                    System.out.println("Task due date updated successfully!");
                    break;

                // Edit Priority
                case 4:
                    System.out.print("Enter new priority: ");
                    int newPriority = scanner.nextInt();
                    scanner.nextLine();
                    task.setPriority(newPriority);
                    saveMemory();
                    System.out.println("Task priority updated successfully!");
                    break;

                // Mark as Completed
                case 5:
                    task.setIsCompleted(true);
                    saveMemory();
                    System.out.println("Task marked as completed!");
                    break;

                // Mark as Incomplete
                case 6:
                    task.setIsCompleted(false);
                    saveMemory();
                    System.out.println("Task marked as incomplete!");
                    break;

                // Delete Task
                case 7:
                    if (rankOf(task) == -1) {
                        System.out.println("Task not found.");
                    } else {
                        taskList.deleteAtRank(rankOf(task));
                        saveMemory();
                        System.out.println("Task deleted successfully!");
                    }
                    break;

                // Quit
                case 0:
                    System.out.println("Quitting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }while(choice != 0 && choice != 1);
    }

    // Helpers

    /**
     * Creates a new task with a unique ID based on the current maximum ID in the task list
     * 
     * @param taskName the name of the task
     * @param dueDate the due date of the task
     * @param priority the priority of the task
     * @return the created task
     */
    private static Task createTask(String taskName, String dueDate, int priority) {
        int maxId = 0;
        for (int i = 0; i < taskList.getSize(); i++) {
            maxId = Math.max(maxId, taskList.elementAtRank(i).getID());
        }
        Task T = new Task(maxId + 1, taskName, dueDate, priority); // Start ID at 1 so no conflicts with 0 option
        T.setID(maxId + 1);
        return T;
    }

    /**
     * Finds the rank of a task in the task list
     * 
     * @param t the task to find
     * @return the rank of the task, or -1 if not found
     */
    private static int rankOf(Task t) {
        for (int i = 0; i < taskList.getSize(); i++) {
            if (taskList.elementAtRank(i) == t) return i;
        }
        return -1;
    }

    /**
     * Orders tasks by a specified filter
     * 
     * @param c the comparator to use for sorting
     */
    private static void orderTasksByFilter(Comparator<Task> c){
        MergeSort<Task> m = new MergeSort<>();
        m.sort(taskList, c);
    }

    /**
     * Adds test tasks to the task list for testing purposes
     */
    private static void testTask(){
        // Overdue Tasks
        taskList.add(createTask("Return library books", "20261120", 2));
        taskList.add(createTask("Submit lab report", "20261125", 1));
        taskList.add(createTask("Pay parking ticket", "20261126", 1));

        // Due Soon Tasks
        taskList.add(createTask("Study for Data Structures exam", "20261128", 1));
        taskList.add(createTask("Pay phone bill", "20261128", 1));   // ties with the one above
        taskList.add(createTask("Buy groceries", "20261129", 3));
        taskList.add(createTask("Do laundry", "20261129", 2));
        taskList.add(createTask("Clean bedroom", "20261129", 4));

        // Due Next Week tasks
        taskList.add(createTask("Finish Java assignment", "20261201", 1));
        taskList.add(createTask("Call mechanic", "20261201", 3));
        taskList.add(createTask("Reply to emails", "20261202", 2));
        taskList.add(createTask("Work on group presentation", "20261202", 2));
        taskList.add(createTask("Go rock climbing", "20261203", 4));
        taskList.add(createTask("Review AVL trees", "20261203", 1));
        taskList.add(createTask("Update resume", "20261204", 3));
        taskList.add(createTask("Water plants", "20261204", 5));

        // Due Later Tasks
        taskList.add(createTask("Finish research paper", "20261205", 1));
        taskList.add(createTask("Clean car", "20261206", 5));
        taskList.add(createTask("Plan weekend activities", "20261206", 5));
        taskList.add(createTask("Meal prep for the week", "20261207", 3));
        taskList.add(createTask("Backup computer files", "20261208", 4));
        taskList.add(createTask("Organize desktop files", "20261210", 5));

        // Completed Tasks
        Task done1 = createTask("Attend boxing practice", "20261126", 3);
        done1.setIsCompleted(true);
        taskList.add(done1);

        Task done2 = createTask("Watch lecture recording", "20261127", 2);
        done2.setIsCompleted(true);
        taskList.add(done2);

        Task done3 = createTask("Review merge sort", "20261124", 1);
        done3.setIsCompleted(true);
        taskList.add(done3);
    }

    // Sorting

    /**
     * Filters tasks based on user input and sorts them
     * 
     * @param scanner Scanner object for user input
     */
    private static void filterToSort(Scanner scanner){
        int choice;
        System.out.println("\nHow would you like your tasks organized?");
        do{
            choice = filter(scanner);
            switch(choice){
                // Return to Main Menu
                case 1:
                    System.out.println("Returning to Main Menu...");
                    break;

                // Sort by ID
                case 2:
                    System.out.println("Sorting...");
                    orderTasksByFilter(Comparator.comparing(Task::getID));
                    listAllTasks();
                    System.out.println("\nSorted by: ID");
                    break;

                // Sort by Name
                case 3:
                    System.out.println("Sorting...");
                    orderTasksByFilter(Comparator.comparing(Task::getName));
                    listAllTasks();
                    System.out.println("\nSorted by: Name");
                    break;

                // Sort by Priority
                case 4:
                    System.out.println("Sorting...");
                    orderTasksByFilter(Comparator.comparing(Task::getPriority));
                    listAllTasks();
                    System.out.println("\nSorted by: Priority");
                    break;

                // Sort by Time Left
                case 5:
                    System.out.println("Sorting...");
                    orderTasksByFilter(Comparator.comparing(Task::getTimeLeft));
                    listAllTasks();
                    System.out.println("\nSorted by: TimeLeft");
                    break;

                // Quit
                case 0:
                    System.out.println("Quitting... Remember me!");
                    break;
                default:
                    System.out.println("Invalid Filter!");
                    
            }
        }while(choice != 0 && choice != 1);
    }

    /**
     * Prompts the user to choose a filter for sorting tasks
     * 
     * @param scanner
     * @return
     */
    private static int filter(Scanner scanner){
        System.out.println("1. Return");
        System.out.println("2. By ID (Default)");
        System.out.println("3. By Name");
        System.out.println("4. By Priority");
        System.out.println("5. By Time Left");
        System.out.println("0. Quit");
        System.out.print("Choose a filter: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    /**
     * Displays the top n recommended tasks based on priority and time left
     * 
     * @param n number of tasks to show
     */
    private static void recommendedTasks(int n){
        LinkedPriorityQueue<Task> pq = new LinkedPriorityQueue<>(
        Comparator.comparing(Task::getPriority).thenComparing(Task::getTimeLeft)); // 

        // Add tasks to queue
        for (int i = 0; i < taskList.getSize(); i++) {
            Task t = taskList.elementAtRank(i);
            if (!t.isCompleted()) pq.enqueue(t);
        }

        // Empty case
        if (pq.isEmpty()) {
            System.out.println("No recommended tasks, You're good for now...");
            return;
        }

        // Display top n tasks
        for (int i = 0; i < n && !pq.isEmpty(); i++) {
            System.out.println(pq.dequeue()); //removes the best remaining task
        }
    }

    // Listing

    /**
     * Lists all tasks in the task list
     */
    private static void listAllTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nAll Tasks:");
            for (int i = 0; i < taskList.getSize(); i++) { 
                Task task = taskList.elementAtRank(i);
                System.out.println(task.toString());
            }
        }
    }

    /**
     * Lists tasks based on a specified filter
     * 
     * @param filter the predicate to filter tasks
     * @param c the comparator to sort tasks
     * @return true if tasks were listed, false if no tasks matched the filter
     */
    private static boolean listTasksByFilter(Predicate<Task> filter, Comparator<Task> c) {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return false;
        }

        ArrayList<Task> filteredTasks = new ArrayList<>(); // Temp arraylist for sorting and filtering tasks
        
        for(int i = 0; i < taskList.getSize(); i++){
            Task task = taskList.elementAtRank(i);
            if(filter.test(task)){
                filteredTasks.add(task);
            }
        }
        // No tasks matching filter
        if(filteredTasks.isEmpty()){
            return false;
        }

        // Sort the filtered tasks
        filteredTasks.sort(c);

        // Display the filtered and sorted tasks
        for(Task task : filteredTasks){
            System.out.println(task.toString());
        }
        return true;
    }

    // Date checker

    /**
     * Checks if a given date string is valid and not in the past
     * 
     * @param date the date string in YYYYMMDD format
     * @return true if valid date
     */
    private static boolean checkValidDate(String date){

        // Length check
        if (date == null || date.length() != 8) return false;
        for (int i = 0; i < 8; i++) {
            char c = date.charAt(i);
            if (c < '0' || c > '9') return false;
        }

        // Split the date into year, month, and day
        int year  = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(4, 6));
        int day   = Integer.parseInt(date.substring(6, 8));

        // Days in a Month, Month in a year check
        if (month < 1 || month > 12 || day < 1) return false;

        // Ordered checks for days in a month with leap yaer
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int maxDay = daysInMonth[month - 1];
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        if (month == 2 && leap) maxDay = 29;

        if (day > maxDay) return false;

        // Check if past date
        LocalDate today = LocalDate.now();
        int todayNum = today.getYear() * 10000
                     + today.getMonthValue() * 100
                     + today.getDayOfMonth();

        return Integer.parseInt(date) >= todayNum;

    }

    // Memory

    /**
     * Saves the current task list to memory and name
     */
    private static void saveMemory(){
        ArrayList<Task> tasks = new ArrayList<>();
        for (int i = 0; i < taskList.getSize(); i++) {
            tasks.add(taskList.elementAtRank(i));
        }
        Memory.save(name, tasks);
    }

    /**
     * Initializes the task list from memory
     */
    private static void initializeMemory(){
        Memory.SaveData data = Memory.load();
        if (data == null) {
            System.out.println("No tasks found in memory, Guess we are starting fresh...");
            return;
        }
        name = data.name;
        for (Task t : data.tasks) taskList.add(t);
    }

    /**
     * Clears all tasks from memory
     */
    private static void reset() {
        System.out.println("Resetting A.T.L.A.S...");
        Memory.delete();
        taskList = new ArrayRankedSequence<>();
        name = null;
        System.out.println("A.T.L.A.S has been reset... Goodbye!");
    }

}
