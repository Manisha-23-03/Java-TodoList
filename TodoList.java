import java.util.ArrayList;
import java.util.Scanner;
public class TodoList{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            ArrayList<Task>tasks=new ArrayList<>();
            
            while(true){
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3.Mark Task Completed");
            System.out.println("4.Delete Task");
            System.out.println("5.Test Statistics");
            System.out.println("6. Exit");

            int choice=sc.nextInt();
            sc.nextLine();
            System.out.println("You Selected: "+ choice);

            System.out.print("Enter Choice: ");
            choice=sc.nextInt();

            if(choice==1){
                System.out.println("Add Tasks");
            for(int i=1;i<=3;i++){
            System.out.print("Enter Task Name: ");
            String taskName=sc.nextLine();

            Task t1=new Task(taskName);
            tasks.add(t1);
            }
            }
            
            else if(choice==2){
                System.out.println("View Tasks");
            
            System.out.println("\nAll Tasks:");

            for(Task task:tasks){
            System.out.println("Task Name: "+task.taskName);
            System.out.println("Completed: "+task.completed);
            }
            }

            else if(choice==3){
                System.out.println("Enter Task Number:");
                
                for(int  i=0;i<tasks.size();i++){
                    System.out.println((i+1)+"."+tasks.get(i).taskName);
                }

                int taskNo=sc.nextInt();
                sc.nextLine();
                if(taskNo>0 && taskNo<=tasks.size()){
                    tasks.get(taskNo-1).completed=true;
                    System.out.println("Task Marked Completed!");
                }
                else{
                    System.out.println("Invalid Task Number");
                }
            }
            else if(choice==4){
                System.out.print("Enter Task Number to Delete: ");
                int taskNo=sc.nextInt();

                if(taskNo>0&&taskNo<=tasks.size()){
                    tasks.remove(taskNo-1);
                    System.out.println("Task Deleted!");
                }
                else{
                    System.out.println("Invalid Task Number");
                }
            } 
            else if(choice==5){
                int completedCount=0;

                for(Task task:tasks){
                    if(task.completed){
                        completedCount++;
                    }
                }
                int pendingCount=tasks.size()-completedCount;

                System.out.println();
                System.out.println("Total Tasks: "+tasks.size());
                System.out.println("Completed Tasks: "+completedCount);
                System.out.println("Pending Tasks: "+pendingCount);
            }
            else if(choice==6){
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}