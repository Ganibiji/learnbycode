import java.util.*;
import java.util.concurrent.locks.*;

public class Main {
    static class Cache {
        private final Map<String, String> map = new HashMap<>();
        private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

        String get(String key) {
            // Many readers may hold the read lock together
            lock.readLock().lock();
            try { return map.get(key); } finally { lock.readLock().unlock(); }
        }

        void put(String key, String value) {
            // A writer needs the lock alone
            lock.writeLock().lock();
            try { map.put(key, value); } finally { lock.writeLock().unlock(); }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Cache cache = new Cache();
        cache.put("k", "v1");

        cache.lock.readLock().lock();
        Thread reader = new Thread(() -> System.out.println("second reader got " + cache.get("k")));
        reader.start();
        reader.join();                                   // readers do not block each other
        System.out.println("writer may enter now: " + cache.lock.writeLock().tryLock());
        cache.lock.readLock().unlock();

        cache.put("k", "v2");
        System.out.println(cache.get("k"));
    }
}
