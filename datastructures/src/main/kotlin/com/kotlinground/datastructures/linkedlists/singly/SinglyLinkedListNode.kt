package com.kotlinground.datastructures.linkedlists.singly

import com.kotlinground.datastructures.linkedlists.LinkedListNode
import com.kotlinground.datastructures.linkedlists.generateKey

/**
 * Representation of a SinglyLinkedList Node
 */
data class SinglyLinkedListNode<T>(
    override var data: T,
    override var next: SinglyLinkedListNode<T>? = null,
    override val key: String? = generateKey(data)
) : LinkedListNode<T>
