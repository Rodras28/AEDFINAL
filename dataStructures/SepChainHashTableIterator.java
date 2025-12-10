/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * SepChain Hash Table Iterator
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
import dataStructures.exceptions.NoSuchElementException;

class SepChainHashTableIterator<K,V> implements Iterator<Map.Entry<K,V>> {

    private Map<K,V>[] table;
    private int currentTableIndex;
    private Iterator<Map.Entry<K,V>> currentIterator;

    public SepChainHashTableIterator(Map<K,V>[] table) {
        this.table = table;
        rewind();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * @return true iff the iteration has more elements
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public boolean hasNext() {
        if (currentIterator != null && currentIterator.hasNext()) {
            return true;
        }
        for (int i = currentTableIndex + 1; i < table.length; i++) {
            if (!table[i].isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public Map.Entry<K,V> next() {
        if (!hasNext())
            throw new NoSuchElementException();

        if (currentIterator != null && currentIterator.hasNext()) {
            return currentIterator.next();
        }
        

        currentTableIndex++;
        while (currentTableIndex < table.length && table[currentTableIndex].isEmpty()) {
            currentTableIndex++;
        }
        
        currentIterator = table[currentTableIndex].iterator();
        return currentIterator.next();
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     * Time complexity: O(n) best and worst case.
     */
    public void rewind() {
        currentTableIndex = -1;
        currentIterator = null;
        

        for (int i = 0; i < table.length; i++) {
            if (!table[i].isEmpty()) {
                currentTableIndex = i;
                currentIterator = table[i].iterator();
                break;
            }
        }
        
        currentTableIndex = -1;
        currentIterator = null;
    }
}