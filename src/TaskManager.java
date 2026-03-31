import java.util.ArrayList;

 public class TaskManager {
    ArrayList<Task> arr= new ArrayList<>();
    public String add(Task s){
        arr.add(s);
        return "added the task"+s;
    }

    public void view(){
        sort();
        for(Task t:arr ){
            System.out.println(t);
        }
    }

    public String remove(int k){
        for(int i = 0; i < arr.size(); i++){
            if(arr.get(i).id==k){
                Task removed= arr.remove(i);
                System.out.println("Removed the task"+removed);
            }
        }
        return "task not found to remove";
    }

    public String markCompleted(int k){
        for(Task t:arr){
            if(t.id==k){
                t.markCompleted=true;
                return "marked the task"+t;
            }
        }
        return "task not found ";
    }

    //linear search using id
     public String searchId(int k){
        for(Task t: arr){
            if(t.id==k){
                return t.title;

            }
        }
        return "no task found";
     }

     public void sort(){
        arr.sort((a,b)->{
            if(a.priority!=b.priority){
                return a.priority-b.priority;
            }
            return a.duedate.compareTo(b.duedate);
         });
     }
}

