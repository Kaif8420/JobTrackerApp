import java.util.*;

class JobApplication {
    private String companyName;
    private String position;
    private String deadline;
    private int priority; 

    public JobApplication(String companyName, String position, String deadline, int priority) {
        this.companyName = companyName;
        this.position = position;
        this.deadline = deadline;
        this.priority = priority;
    }

    
    public String getCompanyName() { return companyName; }
    public String getPosition() { return position; }
    public String getDeadline() { return deadline; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        return "Company: " + companyName + ", Position: " + position +
               ", Deadline: " + deadline + ", Priority: " + priority;
    }
}


class JobTracker {
    private List<JobApplication> jobs;

    public JobTracker() {
        jobs = new ArrayList<>();
    }

 
    public void addJob(JobApplication job) {
        jobs.add(job);
    }

   
    public void viewJobs() {
        if (jobs.isEmpty()) {
            System.out.println("No job applications found.");
            return;
        }
        for (JobApplication job : jobs) {
            System.out.println(job);
        }
    }

  
    public void searchByCompany(String company) {
        boolean found = false;
        for (JobApplication job : jobs) {
            if (job.getCompanyName().equalsIgnoreCase(company)) {
                System.out.println(job);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No jobs found for company: " + company);
        }
    }

   
    public void sortByDeadline() {
        jobs.sort(Comparator.comparing(JobApplication::getDeadline));
        System.out.println("Jobs sorted by deadline:");
        viewJobs();
    }

  
    public void sortByPriority() {
        jobs.sort(Comparator.comparingInt(JobApplication::getPriority));
        System.out.println("Jobs sorted by priority:");
        viewJobs();
    }
}


public class JobTrackerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JobTracker tracker = new JobTracker();
        int choice;

        do {
            System.out.println("\n==== Job Tracker Menu ====");
            System.out.println("1. Add Job");
            System.out.println("2. View Jobs");
            System.out.println("3. Search by Company");
            System.out.println("4. Sort by Deadline");
            System.out.println("5. Sort by Priority");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter company name: ");
                    String company = sc.nextLine();
                    System.out.print("Enter position: ");
                    String position = sc.nextLine();
                    System.out.print("Enter deadline (YYYY-MM-DD): ");
                    String deadline = sc.nextLine();
                    System.out.print("Enter priority (1=High, 2=Medium, 3=Low): ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    tracker.addJob(new JobApplication(company, position, deadline, priority));
                    System.out.println("Job added successfully!");
                    break;

                case 2:
                    tracker.viewJobs();
                    break;

                case 3:
                    System.out.print("Enter company name to search: ");
                    String searchCompany = sc.nextLine();
                    tracker.searchByCompany(searchCompany);
                    break;

                case 4:
                    tracker.sortByDeadline();
                    break;

                case 5:
                    tracker.sortByPriority();
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
