/**
 * Maxwell Noffsinger
 * Course: Java II
 * Date: 04/09/2026
 * 
 * Creates and tests a hashmap with put, get, remove, size, isEmpty, and containsKey methods.
 * Hashmap has an internal class for the entries that use generics for a key and value. 
 * Each index has a linkedlist, which serves as a bucket for multiple entries. 
 */

import java.util.LinkedList;

public class MyHashMap<K, V> {
    // ── Inner entry class ─────────────────────────────────────────────────
    static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key   = key;
            this.value = value;
        }
    }

    // ── Fields ────────────────────────────────────────────────────────────
    private LinkedList<Entry<K, V>>[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 11;

    // ── Constructor ───────────────────────────────────────────────────────
    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = new LinkedList[DEFAULT_CAPACITY];
        size  = 0;
    }

    // ── Hash helper ───────────────────────────────────────────────────────
    private int hash(K key) {
        // Keys must not be null
        return Math.abs(key.hashCode()) % table.length;
    }

    
    /**
     * ── put ───────────────────────────────────────────────────────────────
     * 
     * puts a new entry into a hashtable
     * 
     * @param key the key of the new entry
     * @param value the value of the new entry
     * @return null, unless a previous key had its value changed, then the old value is returned
     */
    public V put(K key, V value) {
        if (key == null) return null;
        // TODO Step 1: compute the index using hash(key)
        int index = this.hash(key);
        boolean alreadyExists = false;
        V oldValue = null;
        // TODO Step 2: if table[index] is null, create a new LinkedList there
        if (table[index] == null){
            table[index] = new LinkedList<Entry<K,V>>();
        }else{
            // TODO Step 3: walk the list at table[index]
            //   -- compare keys using .equals(), not ==
            //   -- if an entry with the same key already exists, update its value
            //      and return the OLD value (do not increment size)
            for (Entry<K,V> item : table[index] ){
                if (item.key.equals(key)){
                    alreadyExists = true;
                    oldValue = item.value;
                    item.value = value;
                    break;
                }
            }
        }
        // TODO Step 4: no existing entry found -- add a new Entry to the
        //   FRONT of the list (O(1) -- no traversal needed), increment size, return null
        if (alreadyExists == false){
            table[index].addFirst( new Entry<K,V>(key, value));
            size++;
            return null;
        }else{
            return oldValue;
        }
        

    }

    
    /**
     * ── get ───────────────────────────────────────────────────────────────
     * 
     * Gets the value of a key in a hashtable
     * 
     * @param key the key to look for the corresponding value of
     * @return the value associated with the key, null if the key doesn;t exist or if the value is null
     */
    public V get(K key) {
        // TODO Step 1: compute the index using hash(key)
        int index = this.hash(key);

        // TODO Step 2: if table[index] is null, return null (key not present)
        if (table[index] == null){
            return null;
        }else{
            // TODO Step 3: walk the list at table[index]
            //   -- if an entry with a matching key is found, return its value
            for (Entry<K,V> item : table[index] ){
                if (item.key.equals(key)){
                    return item.value;
                }
            }

        }
        

        // TODO Step 4: key was not in the list -- return null

        return null; // replace this 
        // I did not replace it, if the function make sit to this point then it needs to return null
    }

    // 
    /**
     * ── containsKey ───────────────────────────────────────────────────────
     * 
     * determines if a hashtable contains a specified key
     * 
     * @param key the key to search for in the table
     * @return true if the key is present in the table, false otherwise
     */
    public boolean containsKey(K key) {
        // TODO: return true if the key exists in the map, false otherwise
        // Hint: get(key) returns null when the key is not present --
        //   but what if a key IS present and its value is null?
        //   Walk the list directly to be safe.

        for (LinkedList<Entry<K,V>> bucket : table){
            if (bucket == null){
                continue;
            }
            for (Entry<K,V> entry : bucket){
                if (entry.key.equals(key)){
                    return true;
                }
            }
        }

        return false; // replace this
    }

    // 
    /**
     * ── remove ────────────────────────────────────────────────────────────
     * 
     * removes a key value pair from a table
     * 
     * @param key the key to hunt for and remove
     * @return the value of the removed entry, null if the key does not exist
     */
    public V remove(K key) {
        // TODO Step 1: compute the index using hash(key)
        int index = this.hash(key);
        // TODO Step 2: if table[index] is null, return null (nothing to remove)
        if (table[index] == null){
            return null;
        }
        // TODO Step 3: walk the list at table[index]
        //   -- compare keys using .equals(), not ==
        //   -- if an entry with a matching key is found:
        //      remove it from the list, decrement size, return its value
        //   -- You cannot remove from a list inside a for-each loop.
        //      Use an iterator: Iterator<Entry<K,V>> it = table[index].iterator()
        //      then it.remove() when you find the match.

        // TODO Step 4: key was not found -- return null

        return null; // replace this
    }

    // ── size ──────────────────────────────────────────────────────────────
    public int size() {
        return size;
    }

    // ── isEmpty ───────────────────────────────────────────────────────────
    public boolean isEmpty() {
        return size == 0;
    }

    
    /**
     * ── Test driver ───────────────────────────────────────────────────────
     * Program entry point. tests the class ceated above.
     * 
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // put -- basic insertions
        map.put("cat", 1);
        map.put("dog", 2);
        map.put("rat", 3);
        map.put("bat", 4);
        map.put("ant", 5);

        System.out.println("Size after 5 insertions: " + map.size());   // 5

        // get -- existing keys
        System.out.println("get(cat): " + map.get("cat"));              // 1
        System.out.println("get(bat): " + map.get("bat"));              // 4

        // get -- missing key
        System.out.println("get(owl): " + map.get("owl"));              // null

        // put -- duplicate key (update)
        map.put("cat", 99);
        System.out.println("get(cat) after update: " + map.get("cat")); // 99
        System.out.println("Size after update: " + map.size());         // 5

        // containsKey
        System.out.println("containsKey(dog): " + map.containsKey("dog")); // true
        System.out.println("containsKey(elk): " + map.containsKey("elk")); // false

        // remove -- existing key
        map.remove("dog");
        System.out.println("get(dog) after remove: " + map.get("dog")); // null
        System.out.println("Size after remove: " + map.size());         // 4

        // remove -- missing key
        map.remove("owl");
        System.out.println("Size after removing missing key: " + map.size()); // 4

        // null value -- a key can legitimately map to null
        map.put("fox", null);
        System.out.println("get(fox): " + map.get("fox"));              // null
        System.out.println("containsKey(fox): " + map.containsKey("fox")); // true
        System.out.println("Size with null value: " + map.size());      // 5

        // forced collision -- "AaAaAa" and "BBBaaa" have the same hashCode in Java
        MyHashMap<String, Integer> collisionMap = new MyHashMap<>();
        collisionMap.put("AaAaAa", 1);
        collisionMap.put("BBBaaa", 2);
        System.out.println("Collision get(AaAaAa): " + collisionMap.get("AaAaAa")); // 1
        System.out.println("Collision get(BBBaaa): " + collisionMap.get("BBBaaa")); // 2
        collisionMap.remove("AaAaAa");
        System.out.println("After remove, get(BBBaaa): " + collisionMap.get("BBBaaa")); // 2
        System.out.println("After remove, size: " + collisionMap.size()); // 1
    }
}
