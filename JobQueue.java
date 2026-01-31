import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class JobQueue {
    private final BlockingQueue<Job> queue = new LinkedBlockingQueue<>();

    public void push(Job job) {
        queue.add(job);
    }

    public Job pop() throws InterruptedException {
        return queue.take();
    }
}