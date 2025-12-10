/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;

import dataStructures.exceptions.EmptyQueueException;

import java.io.Serializable;

public interface Queue<E> extends Serializable{
    /**
     * Returns true iff the queue contains no elements.
     * @return
     */
    boolean isEmpty( );

    /**
     * Returns the number of elements in the queue.
     * @return
     */
    int size( );

    /**
     * Inserts the specified element at the rear of the queue.
     * @param element
     */
    void enqueue( E element );

    /**
     * Returns the element at the front of the queue.
     * @return
     * @throws EmptyQueueException
     */
    E peek() throws EmptyQueueException;
    /**
     * Removes and returns the element at the front of the queue.
     * @return
     * @throws EmptyQueueException
     */
    E dequeue( ) throws EmptyQueueException;
}
