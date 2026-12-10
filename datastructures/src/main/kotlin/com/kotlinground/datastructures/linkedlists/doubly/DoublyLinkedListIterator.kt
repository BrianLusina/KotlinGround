package com.kotlinground.datastructures.linkedlists.doubly

class DoublyLinkedListIterator<T>(val start: DoublyLinkedListNode<T>?) :
    Iterator<DoublyLinkedListNode<T>> {
    private var currentNode = start

    override fun hasNext(): Boolean = currentNode != null

    /**
     * Returns the current node, starting with the head, and then advances the pointer to the next node.
     */
    override fun next(): DoublyLinkedListNode<T> {
        val node = currentNode ?: throw NoSuchElementException()
        currentNode = node.next
        return node
    }
}
