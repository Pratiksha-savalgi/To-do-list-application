import java.util.ArrayList;

public class Task {
    int id;
    String title;
    int priority;
    String duedate;
    boolean markCompleted;

   public Task(int id,String title,int priority,String duedate ){
       this.id=id;
       this.title=title;
       this.priority=priority;
       this.duedate=duedate;
       this.markCompleted=false;
   }

   public String toString(){
       return "ID: " + id +
               ", Title: " + title +
               ", Priority: " + priority +
               ", Due: " + duedate +
               ", Status: " + (markCompleted ? "Completed" : "Pending");
   }

}








