import java.util.*;
class Job {
    String jobName;
    int jobId;
    int priority;
    int timeToComplete;
    long SystemArrivalTime;
    public Job(String name,int id ,int priority,int time){
        this.jobName=name;
        this.jobId=id;
        this.priority=priority;
        this.timeToComplete=time;

    }
}


public class JobMain{
    public static void main(String []args){
        PriorityQueue<Job>pq=new PriorityQueue<>((job1,job2)->job1.priority-job2.priority);
        Scanner sc=new Scanner(System.in);

        System.out.print("Add Total Jobs"+" ");
        int n=sc.nextInt();
        System.out.print("\n");
    //    Job[]obj=new Job[n];//CREATING N JOB OBJ; (No need to store)
        for(int i=0;i<n;i++){
            sc.nextLine();//Clear leftover new line

            System.out.print("Add Name for JOB "+(i+1)+": ");
            String jobName=sc.nextLine();
            System.out.print("\n");

            System.out.print("Add jobId for JOB "+(i+1)+": ");
            int jobId=sc.nextInt();
            System.out.print("\n");

            System.out.print("Add priority for JOB "+(i+1)+": ");
            int priority=sc.nextInt();
            System.out.print("\n");

            System.out.print("Add Time To Complete Job"+(i+1)+" ");
            int timeToComplete=sc.nextInt();
            System.out.print("\n");

           


            Job obj=new Job(jobName,jobId,priority,timeToComplete);
            obj.SystemArrivalTime=System.currentTimeMillis();
            pq.add(obj);//Add job to queue
        }

        System.out.println("Jobs in Priority Order:\n");
        PriorityQueue<Job> temp = new PriorityQueue<>(pq); // Copy to avoid destroying original
        while (!temp.isEmpty()) {
                Job j = temp.poll();
                System.out.println("Job: " + j.jobName + ", Priority: " + j.priority);
        }




        System.out.println("\nJobs are being processed based on Priority:\n");
        while (!pq.isEmpty()) {
            Job current = pq.poll();
            System.out.println("Running: " + current.jobName + 
            " | ID: " + current.jobId + 
            " | Priority: " + current.priority + 
            " | Time: " + current.timeToComplete + " sec ");
            System.out.println("Job being processed: " + current.jobName);
            System.out.println("Current Time: " + System.currentTimeMillis());
            System.out.println("Job Arrival Time: " + current.SystemArrivalTime);
            long waitMs = System.currentTimeMillis() - current.SystemArrivalTime;
            System.out.println("Waiting Time: " + (waitMs / 1000.0) + " sec");

            System.out.print("\n");


            //Making job sleep2
            try{
                Thread.sleep(current.timeToComplete * 1000);

            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
            
            //Adding jobs going under Starvation
            ArrayList<Job>list=new ArrayList<>();
            for(Job obj:pq){
                long waiting=System.currentTimeMillis()-obj.SystemArrivalTime;
                if(waiting>=20000){
                    list.add(obj);
                }
            }
            //Aging
            for (Job job : list) {
                pq.remove(job);
                job.priority = Math.max(1, job.priority - 1);
                System.out.println("Aging applied to Job: " + job.jobName + " | New Priority: " + job.priority);
                pq.add(job);
            }
            

        }

        System.out.println("\nAll jobs completed successfully!");
        System.out.println("Total jobs processed: " + n);
       


    }
}