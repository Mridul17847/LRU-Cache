package com.perapoch.cache;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting LRU Cache Demo...");
        
        // Create an LRU Cache with a maximum of 3 elements
        Cache<Integer, String> cache = CacheFactory.createLRUCache(3);
        
        // Put 3 elements
        System.out.println("Adding 1, 2, 3 to the cache.");
        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");
        
        System.out.println("Cache size: " + cache.size()); // Should be 3
        
        // Access element 1 to make it recently used
        System.out.println("Accessing key 1: " + cache.get(1).orElse("Not found"));
        
        // Put a 4th element, which should evict the least recently used element (which is 2)
        System.out.println("Adding 4 to the cache (this should evict 2).");
        cache.put(4, "Four");
        
        // Check if 2 is evicted
        System.out.println("Is key 2 present? " + cache.get(2).isPresent()); // Should be false
        
        // Check if 1, 3, 4 are present
        System.out.println("Is key 1 present? " + cache.get(1).isPresent()); // Should be true
        System.out.println("Is key 3 present? " + cache.get(3).isPresent()); // Should be true
        System.out.println("Is key 4 present? " + cache.get(4).isPresent()); // Should be true
        
        System.out.println("LRU Cache Demo completed successfully!");
    }
}
