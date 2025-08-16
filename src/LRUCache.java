import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

/**
 * LRU Cache implementation using LinkedHashMap
 */
public class LRUCache<K, V> {
    private final int capacity;
    private final LinkedHashMap<K, V> cache;
    private final ReentrantLock lock = new ReentrantLock();

    /**
     * Constructor for LRUCache
     * 
     * @param capacity: the maximum number of entries in the cache
     */
    public LRUCache(int capacity) {
        this.capacity = capacity;
        // Access order is important for LRU
        // implement LRU behavior by removing the eldest entry
        this.cache = new LinkedHashMap<K, V>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > LRUCache.this.capacity;
            }
        };
    }

    public V get(K key) {
        lock.lock();
        try {
            return cache.getOrDefault(key, null);
        } finally {
            lock.unlock();
        }
    }

    public void put(K key, V value) {
        lock.lock();
        try {
            cache.put(key, value);
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return cache.size();
        } finally {
            lock.unlock();
        }
    }
}
