/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package dataStructures;
/**
 * Binary Tree
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
abstract class BTree<E> extends Tree<E> {

    /**
     * Returns the height of the tree.
     * Time complexity: O(n) best and worst case.
     */
    public int getHeight() {
        if(isEmpty())
            return -1;
        return ((BTNode<E>)root).getHeight();
    }

    /**
     * Return the further left node of the tree
     * @return
     * Time complexity: O(1) best case. O(n) worst case.
     */
    BTNode<E> furtherLeftElement() {
        if (root == null) return null;
        return ((BTNode<E>)root).furtherLeftElement();
    }

    /**
     * Return the further right node of the tree
     * @return
     * Time complexity: O(1) best case. O(n) worst case.
     */
    BTNode<E> furtherRightElement() {
        if (root == null) return null;
        return ((BTNode<E>)root).furtherRightElement();
    }
}