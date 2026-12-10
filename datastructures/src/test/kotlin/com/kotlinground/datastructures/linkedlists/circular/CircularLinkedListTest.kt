package com.kotlinground.datastructures.linkedlists.circular

import org.junit.jupiter.api.Test
import kotlin.test.assertNotNull
import kotlin.test.assertEquals

class CircularLinkedListAppendTest {
    @Test
    fun `should append a new node 7 to linked list (1,2,3,4,5,6) to become (1,2,3,4,5,6,7)`() {
        val data = intArrayOf(1, 2, 3, 4, 5, 6)
        val expected = arrayListOf(1, 2, 3, 4, 5, 6, 7)
        val linkedList = CircularLinkedList<Int>()

        for (d in data) {
            linkedList.append(d)
        }

        linkedList.append(7)

        val actualHead = linkedList.headNode()
        assertNotNull(actualHead)

        assertEquals(1, actualHead.data)

        val actualData = arrayListOf<Int>()
        for (node in linkedList) {
            actualData.add(node.data)
        }

        assertEquals(expected, actualData)
    }
}

class CircularLinkedListPrependTest {
    @Test
    fun `should prepend a new node 7 to linked list (1,2,3,4,5,6) to become (7,1,2,3,4,5,6)`() {
        val data = intArrayOf(1, 2, 3, 4, 5, 6)
        val expected = arrayListOf(7, 1, 2, 3, 4, 5, 6)
        val linkedList = CircularLinkedList<Int>()

        for (d in data) {
            linkedList.append(d)
        }

        linkedList.prepend(7)

        val actualHead = linkedList.headNode()
        assertNotNull(actualHead)

        assertEquals(7, actualHead.data)

        val actualData = arrayListOf<Int>()
        for (node in linkedList) {
            actualData.add(node.data)
        }

        assertEquals(expected, actualData)
    }
}

class CircularLinkedDeleteByKeyTest {
    @Test
    fun `should delete a node 5 from linked list (1-2-3-4-5-6) to become (1-2-3-4-6)`() {
        val data = intArrayOf(1, 2, 3, 4, 5, 6)
        val expected = arrayListOf(1, 2, 3, 4, 6)
        val linkedList = CircularLinkedList<Int>()

        for (d in data) {
            linkedList.append(d)
        }

        val keyOfNodeToDelete = linkedList.first { it.data == 5 }.key
        assertNotNull(keyOfNodeToDelete)

        linkedList.deleteNodeByKey(keyOfNodeToDelete)

        val actualHead = linkedList.headNode()
        assertNotNull(actualHead)

        val actualData = arrayListOf<Int>()
        for (node in linkedList) {
            actualData.add(node.data)
        }

        assertEquals(expected, actualData)
    }
}

class CircularLinkedSplitListTest {
    @Test
    fun `should split linked list (1-2-3-4-5-6) to become ((1-2-3),(4-5-6)`() {
        val data = intArrayOf(1, 2, 3, 4, 5, 6)
        val circularLinkedList = CircularLinkedList<Int>()

        for (d in data) {
            circularLinkedList.append(d)
        }

        val expectedOne = arrayListOf(1, 2, 3)
        val expectedTwo = arrayListOf(4, 5, 6)
        val actual = circularLinkedList.splitList()
        assertNotNull(actual)
        assertNotNull(actual.first)
        assertNotNull(actual.second)

        val actualDataOne = arrayListOf<Int>()
        for (node in actual.first) {
            actualDataOne.add(node.data)
        }

        val actualDataTwo = arrayListOf<Int>()
        for (node in actual.second!!) {
            actualDataTwo.add(node.data)
        }

        assertEquals(expectedOne, actualDataOne)
        assertEquals(expectedTwo, actualDataTwo)
    }
}
