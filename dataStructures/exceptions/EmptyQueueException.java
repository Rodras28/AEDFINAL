/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures.exceptions;

public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("The queue is empty.");
    }
}
