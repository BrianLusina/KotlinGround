package com.kotlinground.datastructures.linkedlists.singly

import com.kotlinground.datastructures.linkedlists.LinkedList
import com.kotlinground.datastructures.trees.compareTo
import java.util.Stack
import com.kotlinground.datastructures.utils.plus
import com.kotlinground.datastructures.utils.rem

class SinglyLinkedList<T>(private var head: SinglyLinkedListNode<T>? = null) :
    LinkedList<SinglyLinkedListNode<T>, T>() {

    override fun iterator(): Iterator<SinglyLinkedListNode<T>> {
        return SinglyLinkedListIterator(head)
    }

    override fun size(): Int {
        if (head == null) {
            return 0
        }

        var count = 0
        var current = head

        while (current != null) {
            count++
            current = current.next
        }

        return count
    }

    override fun headNode(): SinglyLinkedListNode<T>? {
        return head
    }

    override fun append(data: T) {
        val node = SinglyLinkedListNode(data)

        if (head == null) {
            head = node
            return
        }

        var lastNode = head

        while (lastNode?.next != null) {
            lastNode = lastNode.next
        }

        lastNode?.next = node
    }

    override fun prepend(data: T) {
        val node = SinglyLinkedListNode(data)
        node.next = head
        head = node
    }

    override fun countOccurrences(data: T): Int {
        if (head == null) {
            return 0
        }
        var occurrences = 0
        var current = head
        while (current != null) {
            if (current.data == data) {
                occurrences++
            }
            current = current.next
        }
        return occurrences
    }

    override fun getLast(): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun search(node: SinglyLinkedListNode<T>): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun deleteFirst(): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun removeLast(): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun isEmpty(): Boolean {
        return head != null
    }

    override fun detectNodeWithCycle(): SinglyLinkedListNode<T>? {
        if (head?.next == null) {
            return null
        }

        var fastPointer = head
        var slowPointer = head

        while (fastPointer?.next != null) {
            fastPointer = fastPointer.next?.next
            slowPointer = slowPointer?.next

            if (slowPointer == fastPointer) {
                break
            }
        }

        if (fastPointer?.next == null) {
            return null
        }

        var current = head

        while (current != slowPointer) {
            current = current?.next
            slowPointer = slowPointer?.next
        }

        return current
    }

    override fun hasCycle(): Boolean {
        TODO("Not yet implemented")
    }

    override fun reverse() {
        if (head?.next == null) {
            return
        }

        var current = head
        var previous: SinglyLinkedListNode<T>? = null
        var next: SinglyLinkedListNode<T>?

        while (current != null) {
            next = current.next
            current.next = previous
            previous = current
            current = next
        }

        head = previous
    }

    override fun reverseGroups(k: Int): SinglyLinkedListNode<T>? {
        if (head == null || head?.next == null || k <= 1) {
            return head
        }

        // Sentinel node to handle edge cases such as when the head of the linked list is part of the group to reverse.
        // This will be used to keep track of the previous node of the group to reverse
        // Also, it will simplify the return
        val sentinelHead = SinglyLinkedListNode(null as T)
        sentinelHead.next = head
        // Tail will be used to keep track of the last node of the previous group that was reversed. This will be used
        // to connect the last node of the previous group to the head of the current group that is being reversed
        var tail: SinglyLinkedListNode<T>? = sentinelHead

        var trackingNode = head
        var current = head

        fun reverseListHelper(node: SinglyLinkedListNode<T>?): SinglyLinkedListNode<T>? {
            var previous: SinglyLinkedListNode<T>? = null
            var currentNode = node

            while (currentNode != null) {
                val next = currentNode.next
                currentNode.next = previous
                previous = currentNode
                currentNode = next
            }
            return node
        }

        // While the tracking node has not reached the end
        while (trackingNode != null) {
            // Set the count of the current group, we start with 1
            var count = 1
            while (count < k) {
                if(trackingNode != null) {
                    // While we can still move the tracking node and we have not reached the end of the group, we move
                    // the tracking node and increment the count
                    trackingNode = trackingNode.next
                    count += 1
                } else {
                    // We have reached the end of the linked list before reaching the end of the group, so we return as
                    // there is no need to reverse a group that is not complete
                    return sentinelHead.next
                }
            }

            // only perform below if we have enough nodes inside k-group and haven't reached end. node is currently at
            // the tail of the k-group after reversal it will be the head of the k-group
            if (trackingNode != null) {
                // track the head of the next k group
                val next = trackingNode.next

                // Sever the list, so we can reverse it
                trackingNode.next = null

                // Reverse list which will return new tail
                val newTail = reverseListHelper(current)

                // re-attach our new tail back to the remaining linked list
                newTail?.next = next

                // setup prev linked list to node, which was once the k-group's tail, but after reversal became the
                // k-group's head
                tail?.next = trackingNode
                // update tail to be the new tail of the reversed group
                tail = newTail

                // update current to be the head of the next k group
                current = next
                trackingNode = next
            }
        }

        return sentinelHead.next
    }

    override fun insert(node: SinglyLinkedListNode<T>, position: Int): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun insertAfter(
        data: T,
        key: Any
    ) {
        TODO("Not yet implemented")
    }

    override fun removeCycle(): SinglyLinkedListNode<T> {
        TODO("Not yet implemented")
    }

    override fun alternateSplit(): Pair<SinglyLinkedListNode<T>, SinglyLinkedListNode<T>> {
        if (head == null) {
            throw IllegalArgumentException("Cannot split linked list with no head")
        }
        if (head!!.next == null) {
            throw IllegalArgumentException("Cannot split linked list with only 1 node")
        }

        var current = head
        val first = current
        val second = current?.next

        while (current?.next != null) {
            val temp = current.next
            if (temp != null) {
                current.next = temp.next
            }

            if (current.next != null && current.next!!.next != null) {
                if (temp != null) {
                    temp.next = current.next!!.next
                }
            } else {
                if (temp != null) {
                    temp.next = null
                }
            }

            current = current.next
        }

        return Pair(first!!, second!!)
    }

    override fun pairwiseSwap(): SinglyLinkedListNode<T>? {
        // if the head is null, nothing to do here
        if (head == null) {
            return head
        }

        var current = head

        // Only traverse as long as we have 2 nodes left
        while (current?.next != null) {
            // if the data in the pair of nodes is the same
            if (current.data == current.next?.data) {
                // move on to the next pair
                current = current.next?.next
            } else {
                // swap the data
                val temp = current.data
                current.data = current.next!!.data
                current.next?.data = temp

                // move to the next pair
                current = current.next?.next
            }
        }

        return head
    }

    // TODO: swap nodes in place
    override fun swapNodesAtKthAndKPlusOne(k: Int): SinglyLinkedListNode<T>? {
        val current = head
        var a = current
        var b = current

        for (next in 1..k) {
            a = a?.next
        }

        val node = a
        a = a?.next

        while (a != null) {
            a = a.next
            b = b?.next
        }

        val temp = node?.data
        node?.data = b!!.data
        b?.data = temp!!

        return head
    }

    override fun deleteNode(node: SinglyLinkedListNode<T>) {
        TODO("Not yet implemented")
    }

    /**
     * Deletes the node at the given zero-based position and returns the deleted node.
     * @param position [Int] zero-based index of the node to delete
     * @return [SinglyLinkedListNode] the deleted node, or null if the list is empty
     * @throws IllegalArgumentException if the position is negative or beyond the end of the list
     */
    override fun deleteNodeAtPosition(position: Int): SinglyLinkedListNode<T>? {
        require(position >= 0) { "Invalid position $position, position must not be negative" }

        if (head == null) {
            return null
        }

        if (position == 0) {
            val deleted = head
            head = deleted?.next
            return deleted
        }

        // walk to the node just before the one being deleted
        var previous = head
        for (ignored in 1 until position) {
            previous = previous?.next
            requireNotNull(previous) { "Invalid position $position found, reached end of list" }
        }

        val deleted = previous?.next
        requireNotNull(deleted) { "Invalid position $position found, reached end of list" }

        previous?.next = deleted.next
        return deleted
    }

    override fun deleteNodeByKey(key: String) {
        var current = head

        // If the data we are deleting is at the head, then change the head to the next node in the linked list
        // and return
        if (current != null && current.key == key) {
            this.head = current.next;
            return
        }

        // this will be used to keep track of the previous node of the node to delete
        var previous: SinglyLinkedListNode<T>? = null

        // we move the pointer down the LinkedList until we find the Node whose data matches what we want to delete
        while (current != null && current.key != key) {
            previous = current;
            current = current.next;
        }

        //if there is no node that matches the condition above, we exit
        if (current == null) {
            return
        }

        // re-assign the pointers of the nodes around the node to delete. That is, moving the previous node's next
        // pointer to the current node's next pointer. This essentially 'deletes' the node by the data attribute
        previous?.next = current.next
        return
    }

    override fun deleteNodesByKey(key: String): Collection<SinglyLinkedListNode<T>> {
        if (head == null) {
            return emptyList()
        }

        var current = head
        val deletedNodes = arrayListOf<SinglyLinkedListNode<T>>()

        while (current != null) {
            if (current.key == key) {
                deleteNodeByKey(current.key!!)
                deletedNodes.add(current)
            }
            current = current.next
        }

        return deletedNodes
    }

    override fun deleteMiddle(): SinglyLinkedListNode<T>? {
        if (head == null || head?.next == null) {
            return null
        }

        val nodeCount = size()
        val middleIndex = nodeCount / 2

        var current = head

        for (x in 0 until middleIndex - 1) {
            current = current?.next
        }

        val middleNode = current?.next

        current?.next = current?.next?.next

        return middleNode
    }

    fun deleteMiddle2Pointers(): SinglyLinkedListNode<T>? {
        if (head == null || head?.next == null) {
            return null
        }

        var slowPointer = head
        var fastPointer = head?.next?.next

        while (fastPointer?.next != null) {
            slowPointer = slowPointer?.next
            fastPointer = fastPointer.next?.next
        }

        val middleNode = slowPointer?.next

        slowPointer?.next = slowPointer.next?.next

        return middleNode
    }

    fun deleteNthLastNode(n: Int): SinglyLinkedListNode<T>? {
        checkNotNull(head) {
            "Cannot delete from empty linked list"
        }

        val lengthOfLinkedList = size()

        if (n < 0 || n > lengthOfLinkedList) {
            throw IllegalArgumentException("Position $n is out of bounds")
        }

        if (head?.next == null) {
            return head
        }

        val positionOfNodeToDelete = lengthOfLinkedList - n

        deleteNodeAtPosition(positionOfNodeToDelete)

        return head
    }

    override fun findMiddleNode(): SinglyLinkedListNode<T>? {
        if (head == null || head?.next == null) {
            return null
        }

        var slowPointer = head
        var fastPointer = head?.next?.next

        while (fastPointer?.next != null) {
            slowPointer = slowPointer?.next
            fastPointer = fastPointer.next?.next
        }

        return slowPointer?.next
    }

    override fun swapNodes(dataOne: T, dataTwo: T) {
        if (head == null) {
            throw Exception("Empty LinkedList")
        }

        if (dataOne == dataTwo) {
            return
        }

        var currentOne = head
        var currentTwo = head

        while (currentOne != null && currentOne.data != dataOne) {
            currentOne = currentOne.next
        }

        while (currentTwo != null && currentTwo.data != dataTwo) {
            currentTwo = currentTwo.next
        }

        if (currentOne == null || currentTwo == null) {
            return
        }

        val tempOne = currentOne.data
        val tempTwo = currentTwo.data

        currentOne.data = tempOne
        currentTwo.data = tempTwo
    }

    override fun pop(): SinglyLinkedListNode<T>? {
        // if there is no head node, return null
        if (head == null) {
            return null;
        }

        // If the head node has no next pointer, then the linked list has a size of 1, assign the head
        // node to null after setting the value in a variable that will be returned
        if (head?.next == null) {
            val node = head
            head = null
            return node
        }

        // The linked list has a size of at least 2, so, we set 2 pointers. the current is the pointer to the current
        // node
        // the previous is a pointer reference to the node before the current pointer.
        var current = head
        var previous: SinglyLinkedListNode<T>? = head

        // We iterate through the linked list. As we move the next pointer down the linked list we also need to ensure
        // that we are moving the previous pointer down the linked list
        while (current?.next != null) {
            previous = current
            current = current.next
        }

        // Assign the previous pointer's next to null and return current
        previous?.next = null
        return current
    }

    override fun shift(): T? {
        TODO("Not yet implemented")
    }

    override fun oddEvenList(): SinglyLinkedListNode<T>? {
        if (head?.next == null) {
            return head
        }

        var odd = head
        var even = head?.next
        val evenHead = even

        while (even?.next != null) {
            odd?.next = even.next
            odd = odd?.next
            even.next = odd?.next
            even = even.next
        }

        odd?.next = evenHead
        return head
    }

    override fun removeDuplicates(): SinglyLinkedListNode<T>? {
        if (head == null || head?.next == null) {
            return head
        }

        val seen = hashMapOf<T, Boolean>()
        var current = head
        var previous: SinglyLinkedListNode<T>? = null

        while (current != null) {
            if (seen.containsKey(current.data)) {
                // skip the duplicate by linking the previous node to the node after it
                previous?.next = current.next
            } else {
                seen[current.data!!] = true
                previous = current
            }
            current = current.next
        }

        return head
    }

    override fun nthToLastNode(n: Int): SinglyLinkedListNode<T>? {
        require(n >= 0) { "N $n must be greater than or equal to 0" }

        if (head == null) {
            return null
        }

        require(n <= size()) { "N $n must be less than or equal to size of linked list" }

        var fastPointer = head
        var slowPointer = head

        for (i in 0 until n) {
            fastPointer = fastPointer?.next
            if (fastPointer == null) {
                return null
            }
        }

        while (fastPointer != null) {
            fastPointer = fastPointer.next
            slowPointer = slowPointer?.next
        }

        return slowPointer
    }

    override fun rotate(k: Int): SinglyLinkedListNode<T>? {
        if (k == 0 || head == null || (head != null && head?.next == null)) {
            return head
        }

        // initialize two pointers, a pivot node which will be set to the pivot point & last node which will be set to
        // the tail of the linked list. count helps in making the pivot_node & the last_node point to the right nodes in
        // the linked list.
        var pivotNode = head
        var lastNode = head
        var previous: SinglyLinkedListNode<T>? = null
        var count = 0

        // pivot_node and the last_node pointers are moved to the right positions as long as the pivot_node pointer is
        // not None & the count is less than the k position. Additionally, previous is updated to the pivot_node to
        // mark the previous node(or the node before the pivot point)
        while (pivotNode != null && count < k) {
            previous = pivotNode
            pivotNode = pivotNode.next
            lastNode = lastNode?.next
            count++
        }

        // this positions the first pointer correctly
        pivotNode = previous

        // now we move the last_node pointer to the last node in the linked list. This also keeps track of the previous
        // node before the last node
        while (lastNode != null) {
            previous = lastNode
            lastNode = lastNode.next
        }

        lastNode = previous

        // make the last node's next pointer point to the head node, This temporarily makes the linked list circular
        lastNode?.next = head
        // the new head node is now the next node after the pivot point.
        head = pivotNode?.next

        // next we set the pivot points' next node. This breaks the circular linked list into a linear linked list
        pivotNode?.next = null

        return head
    }

    override fun isPalindrome(): Boolean {
        if (head == null || head?.next == null) {
            return true
        }
        var firstPointer = head
        val stack = Stack<T>()

        while (firstPointer != null) {
            stack.push(firstPointer.data)
            firstPointer = firstPointer.next
        }

        firstPointer = head

        while (stack.isNotEmpty()) {
            val data = stack.pop()
            if (data != firstPointer?.data) {
                return false
            }
            firstPointer = firstPointer?.next
        }

        return true
    }

    fun isPalindromeTwoPointers(): Boolean {
        if (head == null || head?.next == null) {
            return true
        }
        var firstPointer = head
        var lastPointer = head
        val previous = arrayListOf<SinglyLinkedListNode<T>>()
        var i = 0

        while (lastPointer != null) {
            previous.add(lastPointer)
            lastPointer = lastPointer.next
            i++
        }

        lastPointer = previous[i - 1]
        var count = 0

        while (count <= i / 2 + 1) {
            if (previous[previous.size - count - 1].data != firstPointer?.data) {
                return false
            }
            firstPointer = firstPointer?.next
            count++
        }

        return true
    }

    override fun moveTailToHead() {
        if (head != null && head?.next != null) {
            var last = head
            var secondToLast: SinglyLinkedListNode<T>? = null
            while (last?.next != null) {
                secondToLast = last
                last = last.next
            }
            last?.next = head
            secondToLast?.next = null
            head = last
        }
    }

    operator fun <T : Number> plus(other: SinglyLinkedList<T>): SinglyLinkedList<T> {
        var firstHead = head
        var secondHead = other.head
        val summedList = SinglyLinkedList<T>()

        var carry = 0

        while (firstHead != null || secondHead != null) {
            val i = firstHead?.data ?: 0
            val j = secondHead?.data ?: 0

            val s = (i + j + carry) as T

            if (s >= 10) {
                carry = 1
                val remainder = s.rem(10)
                summedList.append(remainder as T)
            } else {
                carry = 0
                summedList.append(s)
            }

            if (firstHead != null) {
                firstHead = firstHead.next
            }
            if (secondHead != null) {
                secondHead = secondHead.next
            }
        }

        return summedList
    }

    override fun pairsWithSum(target: T): Collection<Pair<SinglyLinkedListNode<T>, SinglyLinkedListNode<T>>> {
        TODO("Not yet implemented")
    }
}
