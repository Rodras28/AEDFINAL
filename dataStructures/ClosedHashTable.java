/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * Closed Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class ClosedHashTable<K,V> extends HashTable<K,V> {

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.5f;
    static final float MAX_LOAD_FACTOR =0.8f;
    static final int NOT_FOUND=-1;

    // removed cell
    static final Entry<?,?> REMOVED_CELL = new Entry<>(null,null);

    // The array of entries.
    private Entry<K,V>[] table;

    /**
     * Constructors
     */

    public ClosedHashTable( ){
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ClosedHashTable( int capacity ){
        super(capacity);
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        // Compiler gives a warning.
        table = (Entry<K,V>[]) new Entry[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            table[i] = null;
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
    }



    /**
     * Linear Proving
     * @param key to search
     * @return the index of the table, where is the entry with the specified key, or null
     * Time complexity: O(1) best case. O(n) worst case.
     */
    int searchLinearProving(K key) {
        int index = Math.abs(key.hashCode()) % table.length;
        int initialIndex = index;

        do {
            if (table[index] == null) {
                return index; 
            }
            if (table[index] != REMOVED_CELL && table[index].key().equals(key)) {
                return index; 
            }
            index = (index + 1) % table.length;
        } while (index != initialIndex);

        return NOT_FOUND; 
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
    @Override
    public V get(K key) {
        int index = searchLinearProving(key);
        if (index != NOT_FOUND && table[index] != null && table[index] != REMOVED_CELL && table[index].key().equals(key)) {
            return table[index].value();
        }
        return null;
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
    @Override
    public V put(K key, V value) {
        if (isFull())
            rehash();
        
        int index = searchLinearProving(key);
        
        if (index == NOT_FOUND) return null; 

        if (table[index] != null && table[index] != REMOVED_CELL && table[index].key().equals(key)) {
            V oldValue = table[index].value();
            table[index] = new Entry<>(key, value);
            return oldValue;
        } else {
            table[index] = new Entry<>(key, value);
            currentSize++;
            return null;
        }
    }

     @SuppressWarnings("unchecked")
     private void rehash(){
        int newCapacity = nextPrime(table.length * 2);
        Entry<K,V>[] oldTable = table;
        
        table = (Entry<K,V>[]) new Entry[newCapacity];
        currentSize = 0;
        maxSize = (int)(newCapacity * MAX_LOAD_FACTOR);
        
        for (Entry<K,V> entry : oldTable) {
            if (entry != null && entry != REMOVED_CELL) {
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
    @Override
    public V remove(K key) {
        int index = searchLinearProving(key);
        if (index != NOT_FOUND && table[index] != null && table[index] != REMOVED_CELL && table[index].key().equals(key)) {
            V oldValue = table[index].value();
            @SuppressWarnings("unchecked")
            Entry<K,V> removed = (Entry<K,V>) REMOVED_CELL;
            table[index] = removed;
            currentSize--;
            return oldValue;
        }
        return null;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     * Time complexity: O(1) best case. O(n) worst case.
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new FilterIterator<Entry<K,V>>(new ArrayIterator<Entry<K,V>>(table, table.length), entry -> entry != null && entry != REMOVED_CELL);
    }
}