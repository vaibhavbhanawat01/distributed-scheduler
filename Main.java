public class Main {
    public static void main(String[] args) {
        JobRepository repo = new InMemoryJobRepository();
        JobQueue queue = new JobQueue();
        LockManager lockManager = new InMemoryLockManager();

        JobScheduler scheduler = new JobScheduler(repo, queue, lockManager);
        scheduler.start();

        // Start workers
        for (int i = 1; i <= 3; i++) {
            new Thread(new Worker("worker-" + i, queue, repo, lockManager)).start();
        }

        // Submit sample job
        Job demo = new Job("job1", () -> System.out.println("Hello World"), 
                           System.currentTimeMillis(), 3);
        scheduler.submit(demo);
    }
}
