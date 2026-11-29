package ATLASPROJECT;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.io.Serializable;

public class Task implements Serializable {
    private int ID;
    private String name;
    private String dueDate; // Format: YYYYMMDD
    private int priority;
    private boolean isCompleted;
    private long timeLeft; // in minutes
    private static final DateTimeFormatter format = DateTimeFormatter.BASIC_ISO_DATE;
    
/**
 * Creates a new Task with the specified parameters.
 * 
 * @param taskID Custom ID for the task
 * @param taskName Name of the task
 * @param dueDate Due date of the task in YYYYMMDD format
 * @param priority Priority of the task 1-5, 1 high
 * @param isCompleted if its complete
 * @param timeLeft Time left for the task in minutes
 */
public Task(int taskID, String taskName, String dueDate, int priority, boolean isCompleted, long timeLeft){
    this.ID = taskID;
    this.name = taskName;
    this.dueDate = dueDate;
    this.priority = priority;
    this.isCompleted = isCompleted;
    this.timeLeft = timeLeft;
}

/**
 * Creates a new Task with the abstracted parameters.
 * 
 * @param taskID Custom ID for the task
 * @param taskName Name of the task
 * @param dueDate Due date of the task in YYYYMMDD format
 * @param priority Priority of the task 1-5, 1 high
 */
public Task(int taskID, String taskName, String dueDate, int priority) {
    this.ID = taskID;
    this.name = taskName;
    this.dueDate = dueDate;
    this.priority = priority;
    this.isCompleted = false;
    this.timeLeft = getTimeLeft();
}
    

    public int getID() {
        return ID;
        }
    public String getName() {
        return name;
        
    }
    public String getDueDate() {
        return dueDate;
        
    }
    public int getPriority() {
        return priority;
        
    }
    public boolean isCompleted() {
        return isCompleted;
        
    }

    public long getTimeLeft() {
        LocalDate time = LocalDate.now();
        String T = time.toString();
        timeLeft = ChronoUnit.DAYS.between(LocalDate.parse(T.replace("-", ""), format), LocalDate.parse(this.dueDate, format));
        return timeLeft;
    }

    public void setID(int i){
        ID = i;
    }

    public void setName(String n){
        name = n;
    }

    public void setDueDate(String d){
        dueDate = d;
    }

    public void setPriority(int p){
        priority = p;
    }

    public void setIsCompleted(boolean c){
        isCompleted = c;
    }

    public String toString(){

        int year  = Integer.parseInt(dueDate.substring(0, 4));
        int month = Integer.parseInt(dueDate.substring(4, 6));
        int day   = Integer.parseInt(dueDate.substring(6, 8));
        
        String taskDesc = "";
        if(isCompleted)
            taskDesc += "\nTASK COMPLETE!";
        taskDesc += "\nID: " + ID;
        taskDesc += "\nTask: " + name;
        taskDesc += "\nDue: " + month + "/" + day + "/" + year;
        taskDesc += "\nPriority: " + priority;
        if(getTimeLeft() > 0){
        taskDesc += "\nTime Left: " + getTimeLeft() + " days";
        }
        else if(getTimeLeft() == 0){
            taskDesc += "\nDUE TODAY!";
        }
        else if(getTimeLeft() < 0){
            if(!isCompleted)
                taskDesc += "\nTime Left: " + Math.abs(getTimeLeft()) + " days OVERDUE!!!";
            else
                taskDesc += "\nTime Since Due: " + Math.abs(getTimeLeft()) + " days";
        }
        taskDesc += "\nComplete: " + isCompleted;
        return taskDesc;

    }
    
}
