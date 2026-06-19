package com.practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> extends LinkedHashMap<K,V> {

    private final int initialCapacity;

    public LRUCache(int initialCapacity) {
        super(initialCapacity, .75f, true);
        this.initialCapacity =initialCapacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K,V> eldest){
        return size() > initialCapacity;
    }

    public static void main(String[] args){
        LRUCache<Integer, String> lruCache = new LRUCache<>(3);

        lruCache.put(1, "ONE");
        lruCache.put(2, "TWO");
        lruCache.put(3, "THREE");
        System.out.println("Initial Cache: " + lruCache);

        lruCache.get(1);
        System.out.println("After accessing 1: " + lruCache);

        lruCache.put(4, "D");
        System.out.println("After adding 4 (evicts 2): " + lruCache);
    }
}
