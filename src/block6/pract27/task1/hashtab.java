package block6.pract27.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;

public class hashtab<K, V> {
    private final List<List<Map.Entry<K, V>>> buckets=new ArrayList<>();

    public hashtab() {
        hashtabInit();
    }

    public void hashtabInit() {
        buckets.clear();
        for (int i=0; i<10; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    public int hashtabHash(K key) {
        return Math.floorMod(key.hashCode(), buckets.size());
    }

    public void hashtabAdd(K key, V value) {
        List<Map.Entry<K, V>> bucket=buckets.get(hashtabHash(key));
        for (Map.Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                entry.setValue(value);
                return;
            }
        }
        bucket.add(new SimpleEntry<>(key, value));
    }

    public V hashtabLookup(K key) {
        for (Map.Entry<K, V> entry : buckets.get(hashtabHash(key))) {
            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public void hashtabDelete(K key) {
        buckets.get(hashtabHash(key)).removeIf(entry->entry.getKey().equals(key));
    }
}
