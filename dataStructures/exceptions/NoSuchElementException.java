/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures.exceptions;

public class NoSuchElementException extends RuntimeException {
    public NoSuchElementException() {
        super("There is no such element in the list.");
    }
}