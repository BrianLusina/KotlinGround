package com.kotlinground.datastructures.linkedlists.doubly

import com.kotlinground.datastructures.linkedlists.LinkedListNode
import com.kotlinground.datastructures.linkedlists.generateKey

/**
 * Representation of a DoublyLinkedList Node.
 *
 * Nodes point to each other in both directions, so equality, hash code and string representation are based on the
 * node's own data and key only. Using the generated data class versions would follow the next and previous pointers
 * back and forth forever.
 */
class DoublyLinkedListNode<T>(
    override val data: T,
    override var next: DoublyLinkedListNode<T>? = null,
    var previous: DoublyLinkedListNode<T>? = null,
    override val key: String = generateKey(data)
) : LinkedListNode<T> {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DoublyLinkedListNode<*>) return false
        return data == other.data && key == other.key
    }

    override fun hashCode(): Int = 31 * (data?.hashCode() ?: 0) + key.hashCode()

    override fun toString(): String = "DoublyLinkedListNode(data=$data, key=$key)"
}
