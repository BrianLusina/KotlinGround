package com.kotlinground.datastructures.linkedlists.singly

class SinglyLinkedListIterator<T>(val start: SinglyLinkedListNode<T>?) : Iterator<SinglyLinkedListNode<T>> {
    private var currentNode = start

    override fun hasNext(): Boolean = currentNode != null

    /**
     * Returns the current node, starting with the head, and then advances the pointer to the next node.
     */
    override fun next(): SinglyLinkedListNode<T> {
        val node = currentNode ?: throw NoSuchElementException()
        currentNode = node.next
        return node
    }
}
