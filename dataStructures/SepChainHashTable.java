/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * SepChain Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class SepChainHashTable<K,V> extends HashTable<K,V> {

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.75f;
    static final float MAX_LOAD_FACTOR =0.9f;

    // The array of Map with singly linked list.
    private Map<K,V>[] table;

    public SepChainHashTable( ){
        this(DEFAULT_CAPACITY);
    }
    
    @SuppressWarnings("unchecked")
    public SepChainHashTable( int capacity ){
        super(capacity);
        this.maxSize = (int) (capacity * MAX_LOAD_FACTOR);
        this.table = (Map<K,V>[]) new Map[capacity];
        for (int i = 0; i < capacity; i++) {
            this.table[i] = new MapSinglyList<>();
        }
    }

    // Returns the hash value of the specified key.
    protected int hash( K key ){
        return Math.abs( key.hashCode() ) % table.length;
    }
    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public V get(K key) {
        return table[hash(key)].get(key);
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with key,
     * or null if the dictionary does not have an entry with that key
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public V put(K key, V value) {
        if (isFull())
            rehash();
        
        V result = table[hash(key)].put(key, value);
        if (result == null) {
            currentSize++;
        }
        return result;
    }


    @SuppressWarnings("unchecked")
    private void rehash() {
        int newCapacity = nextPrime(table.length * 2);
        Map<K,V>[] oldTable = table;
        
        table = (Map<K,V>[]) new Map[newCapacity];
        for (int i = 0; i < newCapacity; i++) {
            table[i] = new MapSinglyList<>();
        }
        
        currentSize = 0;
        maxSize = (int) (newCapacity * MAX_LOAD_FACTOR);
        
        for (int i = 0; i < oldTable.length; i++) {
            Iterator<Entry<K,V>> it = oldTable[i].iterator();
            while(it.hasNext()) {
                Entry<K,V> entry = it.next();
                put(entry.key(), entry.value());
            }
        }
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public V remove(K key) {
        V result = table[hash(key)].remove(key);
        if (result != null) {
            currentSize--;
        }
        return result;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     * Time complexity: O(n) best and worst case.
     */
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHashTableIterator<>(table);
    }


}