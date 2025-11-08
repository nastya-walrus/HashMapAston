package com.example.util;

public interface MyMap<K, V> extends Iterable<V> {

        V get(K key);
        boolean put(K key, V value);
        boolean remove(K key);
}

