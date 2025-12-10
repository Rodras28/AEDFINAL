/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * AVL Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLSortedMap <K extends Comparable<K>,V> extends AdvancedBSTree<K,V>{
    /**
     * * @param key
     * @param value
     * @return
     * Time complexity: O(1) best case. O(log n) worst case.
     */
    public V put(K key, V value) {
        if (root == null) {
            root = new AVLNode<>(new Entry<>(key, value), null);
            currentSize++;
            return null;
        }
        
        AVLNode<Entry<K,V>> current = (AVLNode<Entry<K,V>>) root;
        AVLNode<Entry<K,V>> parent = null;
        int cmp = 0;
        
        while (current != null) {
            cmp = key.compareTo(current.getElement().key());
            if (cmp == 0) {
                V old = current.getElement().value();
                current.setElement(new Entry<>(key, value));
                return old;
            }
            parent = current;
            if (cmp < 0) current = (AVLNode<Entry<K,V>>) current.getLeftChild();
            else current = (AVLNode<Entry<K,V>>) current.getRightChild();
        }
        
        AVLNode<Entry<K,V>> newNode = new AVLNode<>(new Entry<>(key, value), parent);
        if (cmp < 0) parent.setLeftChild(newNode);
        else parent.setRightChild(newNode);
        currentSize++;
        
        rebalance(newNode);
        
        return null;
    }

    /**
     *
     * @param key whose entry is to be removed from the map
     * @return
     * Time complexity: O(1) best case. O(log n) worst case.
     */
    public V remove(K key) {
        BTNode<Entry<K,V>> node = (BTNode<Entry<K,V>>) root;
        while (node != null) {
            int cmp = key.compareTo(node.getElement().key());
            if (cmp == 0) break;
            if (cmp < 0) node = (BTNode<Entry<K,V>>) node.getLeftChild();
            else node = (BTNode<Entry<K,V>>) node.getRightChild();
        }
        
        if (node == null) return null;
        V oldValue = node.getElement().value();
        
        BTNode<Entry<K,V>> startRebalance = (BTNode<Entry<K,V>>) node.getParent();
        
        if (node.getLeftChild() != null && node.getRightChild() != null) {
            BTNode<Entry<K,V>> successor = ((BTNode<Entry<K,V>>) node.getRightChild()).furtherLeftElement();
            node.setElement(successor.getElement());
            node = successor;
            startRebalance = (BTNode<Entry<K,V>>) node.getParent();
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
            if (startRebalance == node) startRebalance = parent; 
        }
        
        currentSize--;
        
        while(startRebalance != null) {
            rebalance((AVLNode<Entry<K,V>>) startRebalance);
            startRebalance = (BTNode<Entry<K,V>>) startRebalance.getParent();
        }
        
        return oldValue;
    }
    
    private void rebalance(AVLNode<Entry<K,V>> node) {
        while(node != null) {
            updateHeight(node);
            int balance = getBalance(node);
            
            if (balance > 1) { // Left heavy
                AVLNode<Entry<K,V>> leftChild = (AVLNode<Entry<K,V>>) node.getLeftChild();
                if (getBalance(leftChild) < 0) { // Left-Right case
                    node = (AVLNode<Entry<K,V>>) restructure((BTNode<Entry<K,V>>)leftChild.getRightChild());
                } else { // Left-Left case
                    node = (AVLNode<Entry<K,V>>) restructure((BTNode<Entry<K,V>>)leftChild.getLeftChild());
                }
            } else if (balance < -1) { // Right heavy
                AVLNode<Entry<K,V>> rightChild = (AVLNode<Entry<K,V>>) node.getRightChild();
                if (getBalance(rightChild) > 0) { // Right-Left case
                    node = (AVLNode<Entry<K,V>>) restructure((BTNode<Entry<K,V>>)rightChild.getLeftChild());
                } else { // Right-Right case
                    node = (AVLNode<Entry<K,V>>) restructure((BTNode<Entry<K,V>>)rightChild.getRightChild());
                }
            }
            
            // After restructure, node is the new root of the subtree, need to update its height and its children
            updateHeight((AVLNode<Entry<K,V>>) node.getLeftChild());
            updateHeight((AVLNode<Entry<K,V>>) node.getRightChild());
            updateHeight(node);
            
            node = (AVLNode<Entry<K,V>>) node.getParent();
        }
    }
    
    private int height(AVLNode<Entry<K,V>> node) {
        return (node == null) ? 0 : node.getHeight();
    }
    
    private void updateHeight(AVLNode<Entry<K,V>> node) {
        if(node != null)
            node.setHeight(1 + Math.max(height((AVLNode<Entry<K,V>>)node.getLeftChild()), height((AVLNode<Entry<K,V>>)node.getRightChild())));
    }
    
    private int getBalance(AVLNode<Entry<K,V>> node) {
        return (node == null) ? 0 : height((AVLNode<Entry<K,V>>)node.getLeftChild()) - height((AVLNode<Entry<K,V>>)node.getRightChild());
    }
}