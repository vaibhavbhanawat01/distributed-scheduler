public class Worker implements Runnable {
    private final String workerId;
    private final JobQueue queue;
    private final JobRepository repo;
    private final LockManager lockManager;

    public Worker(String id, JobQueue q, JobRepository r, LockManager l) {
        this.workerId = id;
        this.queue = q;
        this.repo = r;
        this.lockManager = l;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Job job = queue.pop();
                execute(job);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void execute(Job job) {
        repo.updateStatus(job.getJobId(), JobStatus.RUNNING);

        try {
            job.getTask().run();
            repo.updateStatus(job.getJobId(), JobStatus.SUCCESS);
        } catch (Exception e) {
            job.incrementRetry();

            if (job.getRetryCount() <= job.getMaxRetries()) {
                repo.updateStatus(job.getJobId(), JobStatus.PENDING);
            } else {
                repo.updateStatus(job.getJobId(), JobStatus.FAILED);
            }
        } finally {
            lockManager.releaseLock(job.getJobId());
        }
    }
}
