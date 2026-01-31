import java.util.UUID;

public class Job {

    private final String jobId;
    private Runnable task;
    private long scheduledAt;
    private int maxRetries;
    private int retryCount;
    private volatile JobStatus status;

    // --- Constructor ---
    public Job(String jobId, Runnable task, long scheduledAt, int maxRetries) {
        this.jobId = (jobId == null) ? UUID.randomUUID().toString() : jobId;
        this.task = task;
        this.scheduledAt = scheduledAt;
        this.maxRetries = maxRetries;
        this.retryCount = 0;
        this.status = JobStatus.PENDING;
    }

    public Job(Runnable task, long scheduledAt, int maxRetries) {
        this(UUID.randomUUID().toString(), task, scheduledAt, maxRetries);
    }

    // --- Getters ---
    public String getJobId() {
        return jobId;
    }

    public Runnable getTask() {
        return task;
    }

    public long getScheduledAt() {
        return scheduledAt;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public JobStatus getStatus() {
        return status;
    }

    // --- Setters ---
    public void setTask(Runnable task) {
        this.task = task;
    }

    public void setScheduledAt(long scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public void setMaxRetries(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    // --- Helper: Increment retry count ---
    public void incrementRetry() {
        this.retryCount++;
    }

    @Override
    public String toString() {
        return "Job{id='" + jobId + '\'' +
                ", status=" + status +
                ", retry=" + retryCount + "/" + maxRetries +
                ", scheduledAt=" + scheduledAt + '}';
    }
}
