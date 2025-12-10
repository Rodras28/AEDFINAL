/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * Map with a singly linked list with head and size
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
class MapSinglyList<K,V> implements Map<K, V> {


    private SinglyListNode<Entry<K,V>> head;

    private int size;

    public MapSinglyList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Returns true iff the dictionary contains no entries.
     *
     * @return true if dictionary is empty
     * Time complexity: O(1) best and worst case.
     */
  
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of entries in the dictionary.
     *
     * @return number of elements in the dictionary
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     * Time complexity: O(1) best case (head). O(n) worst case.
     */
    @Override
    public V get(K key) {
        SinglyListNode<Entry<K,V>> current = head;
        while (current != null) {
            if (current.getElement().key().equals(key)) {
                return current.getElement().value();
            }
            current = current.getNext();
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
     * Time complexity: O(1) best case (head). O(n) worst case.
     */
    
    public V put(K key, V value) {
        SinglyListNode<Entry<K,V>> current = head;
        while (current != null) {
            if (current.getElement().key().equals(key)) {
                V oldValue = current.getElement().value();
                Entry<K,V> newEntry = new Entry<>(key, value);
                current.setElement(newEntry);
                return oldValue;
            }
            current = current.getNext();
        }
        
        // Key not found, insert at head
        Entry<K,V> newEntry = new Entry<>(key, value);
        head = new SinglyListNode<>(newEntry, head);
        size++;
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     * Time complexity: O(1) best case (head). O(n) worst case.
     */
    public V remove(K key) {
        if (isEmpty()) return null;

        if (head.getElement().key().equals(key)) {
            V value = head.getElement().value();
            head = head.getNext();
            size--;
            return value;
        }

        SinglyListNode<Entry<K,V>> prev = head;
        SinglyListNode<Entry<K,V>> current = head.getNext();

        while (current != null) {
            if (current.getElement().key().equals(key)) {
                V value = current.getElement().value();
                prev.setNext(current.getNext());
                size--;
                return value;
            }
            prev = current;
            current = current.getNext();
        }
        return null;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     * Time complexity: O(1) best and worst case.
     */
    public Iterator<Entry<K, V>> iterator() {
        return new SinglyIterator<>(head);
    }

    /**
     * Returns an iterator of the values in the dictionary.
     *
     * @return iterator of the values in the dictionary
     * Time complexity: O(1) best and worst case.
     */
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<V> values() {
        return new ValuesIterator(iterator());
    }

    /**
     * Returns an iterator of the keys in the dictionary.
     *
     * @return iterator of the keys in the dictionary
     * Time complexity: O(1) best and worst case.
     */
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<K> keys() {
        return new KeysIterator(iterator());
    }

}