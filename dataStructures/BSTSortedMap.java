/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;

import dataStructures.exceptions.EmptyMapException;
/**
 * Binary Search Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTSortedMap<K extends Comparable<K>,V> extends BTree<Map.Entry<K,V>> implements SortedMap<K,V>{

    /**
     * Constructor
     */
    public BSTSortedMap(){
        super();
    }
    /**
     * Returns the entry with the smallest key in the dictionary.
     *
     * @return
     * @throws EmptyMapException
     * Time complexity: O(1) best case. O(n) worst case.
     */
    @Override
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Returns the entry with the largest key in the dictionary.
     *
     * @return
     * @throws EmptyMapException
     * Time complexity: O(1) best case. O(n) worst case.
     */
    @Override
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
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
        Node<Entry<K,V>> node=getNode((BTNode<Entry<K,V>>)root,key);
        if (node!=null)
            return node.getElement().value();
        return null;
    }

    private BTNode<Entry<K,V>> getNode(BTNode<Entry<K,V>> node, K key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.getElement().key());
        if (cmp == 0) return node;
        if (cmp < 0) return getNode((BTNode<Entry<K,V>>)node.getLeftChild(), key);
        else return getNode((BTNode<Entry<K,V>>)node.getRightChild(), key);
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
        if (root == null) {
            root = new BTNode<>(new Entry<>(key, value), null);
            currentSize++;
            return null;
        }
        
        BTNode<Entry<K,V>> current = (BTNode<Entry<K,V>>) root;
        BTNode<Entry<K,V>> parent = null;
        int cmp = 0;
        
        while (current != null) {
            cmp = key.compareTo(current.getElement().key());
            if (cmp == 0) {
                V old = current.getElement().value();
                current.setElement(new Entry<>(key, value));
                return old;
            }
            parent = current;
            if (cmp < 0) current = (BTNode<Entry<K,V>>) current.getLeftChild();
            else current = (BTNode<Entry<K,V>>) current.getRightChild();
        }
        
        BTNode<Entry<K,V>> newNode = new BTNode<>(new Entry<>(key, value), parent);
        if (cmp < 0) parent.setLeftChild(newNode);
        else parent.setRightChild(newNode);
        currentSize++;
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
     * Time complexity: O(1) best case. O(n) worst case.
     */
    @Override
    public V remove(K key) {
        BTNode<Entry<K,V>> node = getNode((BTNode<Entry<K,V>>)root, key);
        if (node == null) return null;
        
        V oldValue = node.getElement().value();
        
        if (node.getLeftChild() != null && node.getRightChild() != null) {
            BTNode<Entry<K,V>> successor = ((BTNode<Entry<K,V>>) node.getRightChild()).furtherLeftElement();
            node.setElement(successor.getElement());
            node = successor;
        }
        
        Node<Entry<K,V>> child = (node.getLeftChild() != null) ? node.getLeftChild() : node.getRightChild();
        if (node == root) {
            root = child;
            if (root != null) ((BTNode<Entry<K,V>>)root).setParent(null);
        } else {
            BTNode<Entry<K,V>> parent = (BTNode<Entry<K,V>>) node.getParent();
            if (parent.getLeftChild() == node) parent.setLeftChild(child);
            else parent.setRightChild(child);
            if (child != null) ((BTNode<Entry<K,V>>)child).setParent(parent);
        }
        
        currentSize--;
        return oldValue;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K,V>>) root);
    }

    /**
     * Returns an iterator of the values in the dictionary.
     *
     * @return iterator of the values in the dictionary
     * Time complexity: O(1) best and worst case.
     */
    @Override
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
    @Override
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<K> keys() {
        return new KeysIterator(iterator());
    }
}