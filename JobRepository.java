import java.util.List;

public interface JobRepository {
    void save(Job job);
    Job find(String jobId);
    List<Job> findDueJobs(long now);
    void updateStatus(String jobId, JobStatus status);
}