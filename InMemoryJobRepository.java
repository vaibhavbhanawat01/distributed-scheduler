import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryJobRepository implements JobRepository {
    private final ConcurrentHashMap<String, Job> store = new ConcurrentHashMap<>();

    @Override
    public synchronized void save(Job job) {
        store.put(job.getJobId(), job);
    }

    @Override
    public Job find(String jobId) {
        return store.get(jobId);
    }

    @Override
    public synchronized List<Job> findDueJobs(long now) {
        return store.values()
            .stream()
            .filter(j -> j.getStatus() == JobStatus.PENDING && j.getScheduledAt() <= now).collect(
                Collectors.toList()
            );
    }

    @Override
    public void updateStatus(String jobId, JobStatus status) {
        store.get(jobId).setStatus(status);
    }
}