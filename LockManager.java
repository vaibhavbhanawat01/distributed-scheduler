public interface LockManager {
    boolean acquireLock(String jobId);
    void releaseLock(String jobId);
}