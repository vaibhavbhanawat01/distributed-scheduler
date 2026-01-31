import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLockManager implements LockManager {
    private final Set<String> locks = ConcurrentHashMap.newKeySet();

    public boolean acquireLock(String jobId) {
        return locks.add(jobId); 
    }

    public void releaseLock(String jobId) {
        locks.remove(jobId);
    }
}
