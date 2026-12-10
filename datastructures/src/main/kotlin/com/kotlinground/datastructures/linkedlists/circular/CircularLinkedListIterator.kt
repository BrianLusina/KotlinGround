package com.kotlinground.datastructures.linkedlists.circular

class CircularLinkedListIterator<T>(val start: CircularLinkedListNode<T>?) :
    Iterator<CircularLinkedListNode<T>> {
    private var currentNode = start
    private var exhausted = start == null

    override fun hasNext(): Boolean = !exhausted

    /**
     * Visits every node exactly once, starting at the head. Because the list is circular, iteration stops once the
     * pointer wraps back around to the start node. Identity is used for that check, as node equality is based on
     * the node's key and data rather than its position in the list.
     */
    override fun next(): CircularLinkedListNode<T> {
        val node = currentNode
        if (exhausted || node == null) {
            throw NoSuchElementException()
        }

        currentNode = node.next
        if (currentNode == null || currentNode === start) {
            exhausted = true
        }
        return node
    }
}
