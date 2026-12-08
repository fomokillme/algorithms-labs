import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300_007;
    private static final int A = 31;

    private final ArrayList<LinkedList<Entry<V>>> buckets =
            new ArrayList<>(Collections.nCopies(TABLE_SIZE, null));

    @Override
    public void put(String key, V value) {
        int index = hashByString(key);
        LinkedList<Entry<V>> bucket = buckets.get(index);
        if (bucket == null) {
            bucket = new LinkedList<>();
            buckets.set(index, bucket);
        }

        for (Entry<V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.addLast(new Entry<>(key, value));
    }

    @Override
    public V getValue(String key) {
        LinkedList<Entry<V>> bucket = buckets.get(hashByString(key));
        if (bucket != null) {
            for (Entry<V> entry : bucket) {
                if (entry.key.equals(key)) {
                    return entry.value;
                }
            }
        }
        return null;
    }

    @Override
    public V delete(String key) {
        int index = hashByString(key);
        LinkedList<Entry<V>> bucket = buckets.get(index);
        if (bucket == null) {
            return null;
        }

        Iterator<Entry<V>> iterator = bucket.iterator();
        while (iterator.hasNext()) {
            Entry<V> entry = iterator.next();
            if (entry.key.equals(key)) {
                iterator.remove();
                if (bucket.isEmpty()) {
                    buckets.set(index, null);
                }
                return entry.value;
            }
        }
        return null;
    }

    private int hashByString(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = (hash * A + key.charAt(i)) % TABLE_SIZE;
        }
        return hash;
    }

    private static class Entry<V> {
        private final String key;
        private V value;

        Entry(String key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
