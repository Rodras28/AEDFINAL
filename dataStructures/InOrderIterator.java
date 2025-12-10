/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * In-order Binary Tree iterator
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class InOrderIterator<E> implements Iterator<E> {

    /**
     * Node with the current element
     */
    private BTNode<E> next;

    /**
     * Root Node
     */
    private BTNode<E> root;

    /**
     *
     * @param root
     */
    public  InOrderIterator(BTNode<E> root) {
        this.root=root;
        rewind();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * @return true iff the iteration has more elements
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public boolean hasNext() {
        return next!=null;
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     * Time complexity: O(1) best case. O(n) worst case.
     */
    @Override
    public E next() {
        if (!hasNext())
            throw new NoSuchElementException();
        E elem=next.getElement();
        advance();
        return elem;
    }

    private void advance() {
        
        if (next.getRightChild() != null) {
            next = (BTNode<E>) next.getRightChild();
            while (next.getLeftChild() != null) {
                next = (BTNode<E>) next.getLeftChild();
            }
        } else {
            while (true) {
                if (next.getParent() == null) {
                    next = null;
                    return;
                }
                if (((BTNode<E>) next.getParent()).getLeftChild() == next) {
                    next = (BTNode<E>) next.getParent();
                    return;
                }
                next = (BTNode<E>) next.getParent();
            }
        }
        
    }


    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     * Time complexity: O(1) best case. O(n) worst case.
     */
    public void rewind() {
        if (root==null)
            next=null;
        else
            next=root.furtherLeftElement();
    }
}