import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class JobScheduler {
    private final JobRepository repo;
    private final JobQueue jobQueue;
    private final LockManager lockManager;
    private final ScheduledExecutorService scheduler;

    public JobScheduler(JobRepository r, JobQueue q, LockManager l) {
        this.repo = r; 
        this.jobQueue = q; 
        this.lockManager = l;
        this.scheduler = Executors.newScheduledThreadPool(1);
    }

    public void start() {
        scheduler.scheduleAtFixedRate(() -> {
            long now = System.currentTimeMillis();
            for (Job job : repo.findDueJobs(now)) {
                if (lockManager.acquireLock(job.getJobId())) {
                    jobQueue.push(job);
                }
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    public void submit(Job job) {
        repo.save(job);
    }
}
