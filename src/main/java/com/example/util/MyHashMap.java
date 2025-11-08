package com.example.util;

import java.util.*;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private List<Entry<K, V>>[] table;
    private int size;
    private int threshold;

    public MyHashMap() {
        table = new List[DEFAULT_CAPACITY];
        threshold = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);
    }

    @Override
    public boolean put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        if (size + 1 >= threshold) resize();

        int index = index(key);
        if (table[index] == null) table[index] = new LinkedList<>();

        for (Entry<K, V> entry : table[index]) {
            if (Objects.equals(entry.key, key)) {
                entry.value = value;
                return true;
            }
        }

        table[index].add(new Entry<>(key, value));
        size++;
        return true;
    }

    @Override
    public V get(K key) {
        int index = index(key);
        List<Entry<K, V>> bucket = table[index];
        if (bucket != null) {
            for (Entry<K, V> entry : bucket) {
                if (Objects.equals(entry.key, key)) return entry.value;
            }
        }
        return null;
    }

    @Override
    public boolean remove(K key) {
        int index = index(key);
        List<Entry<K, V>> bucket = table[index];
        if (bucket == null) return false;

        Iterator<Entry<K, V>> it = bucket.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().key, key)) {
                it.remove();
                size--;
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<V> iterator() {
        return new Iterator<>() {
            int tableIndex = 0;
            Iterator<Entry<K, V>> bucketIterator = null;
            int seen = 0;

            @Override
            public boolean hasNext() {
                while ((bucketIterator == null || !bucketIterator.hasNext()) && tableIndex < table.length) {
                    if (tableIndex < table.length && table[tableIndex] != null)
                        bucketIterator = table[tableIndex].iterator();
                    tableIndex++;
                }
                return bucketIterator != null && bucketIterator.hasNext();
            }

            @Override
            public V next() {
                seen++;
                return bucketIterator.next().value;
            }
        };
    }

    private void resize() {
        List<Entry<K, V>>[] oldTable = table;
        table = new List[oldTable.length * 2];
        threshold = (int) (table.length * LOAD_FACTOR);
        size = 0;
        for (List<Entry<K, V>> bucket : oldTable) {
            if (bucket != null) {
                for (Entry<K, V> entry : bucket) {
                    put(entry.key, entry.value);
                }
            }
        }
    }

    private int index(K key) {
        return (key.hashCode() & 0x7fffffff) % table.length;
    }

    private static class Entry<K, V> {
        K key;
        V value;
        Entry(K k, V v) { key = k; value = v; }
    }
}
