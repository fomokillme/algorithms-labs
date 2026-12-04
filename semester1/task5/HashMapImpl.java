import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    private static class Entry<V> {
        String key;
        V value;

        Entry(String key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<LinkedList<Entry<V>>> table =
            new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            table.add(new LinkedList<>());
        }
    }

    private long hashByString(String value) {
        long hash = 0;
        for (Character ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    @Override
    public void put(String key, V value) {
        LinkedList<Entry<V>> bucket =
                table.get((int) hashByString(key));

        for (Entry<V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        bucket.add(new Entry<>(key, value));
    }

    @Override
    public V getValue(String key) {
        LinkedList<Entry<V>> bucket =
                table.get((int) hashByString(key));

        for (Entry<V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    @Override
    public V delete(String key) {
        LinkedList<Entry<V>> bucket =
                table.get((int) hashByString(key));

        Iterator<Entry<V>> it = bucket.iterator();

        while (it.hasNext()) {
            Entry<V> entry = it.next();

            if (entry.key.equals(key)) {
                it.remove();
                return entry.value;
            }
        }

        return null;
    }
}
