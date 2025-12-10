/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures.exceptions;

public class EmptyStackException extends RuntimeException {
    public EmptyStackException() {
        super("The stack is empty.");
    }
}
