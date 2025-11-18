import java.util.Map;
import java.util.concurrent.*;

public class SynchronizationDemo {
    static class Counter {
        private int value;
        public synchronized void inc() { value++; }
        public synchronized int get() { return value; }
    }
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        int threads = 4;
        Thread[] ts = new Thread[threads];
        for (int i = 0; i < threads; i++) {
            ts[i] = new Thread(() -> { for (int k = 0; k < 10000; k++) c.inc(); });
            ts[i].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("counter=" + c.get());

        // Concurrent collection demo
        Map<String, Integer> map = new ConcurrentHashMap<>();
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        for (int i = 0; i < 1000; i++) {
            pool.submit(() -> map.merge("key", 1, Integer::sum));
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("map[key]=" + map.get("key"));
    }
}
