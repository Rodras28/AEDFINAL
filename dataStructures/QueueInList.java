/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;

import dataStructures.exceptions.*;

public class QueueInList<E> implements Queue<E> {

    // Memory of the queue: a list.
    private List<E> list;

    public QueueInList( ){
        list = new SinglyLinkedList<E>();
    }

    /**
     * Returns true iff the queue contains no elements.
     *
     * @return
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Inserts the specified element at the rear of the queue.
     *
     * @param element
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public void enqueue(E element) {
        list.addLast(element);
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return
     * @throws EmptyQueueException
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public E dequeue() {
        if (isEmpty())
            throw new EmptyQueueException();
        return list.removeFirst();
    }
    /**
     * Returns the element at the front of the queue.
     *
     * @return
     * @throws EmptyQueueException
     * Time complexity: O(1) best and worst case.
     */
    @Override
    public E peek() {
        if (isEmpty())
            throw new EmptyQueueException();
        return list.getFirst();
    }
}