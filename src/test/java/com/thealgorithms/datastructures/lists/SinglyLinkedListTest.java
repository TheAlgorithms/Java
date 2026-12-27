package com.thealgorithms.datastructures.lists;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SinglyLinkedListTest {

    /**
     * Initialize a list with natural order values with pre-defined length
     * @param length
     * @return linked list with pre-defined number of nodes
     */
    private SinglyLinkedList createSampleList(int length) {
        List<SinglyLinkedListNode> nodeList = new ArrayList<>();
        for (int i = 1; i <= length; i++) {
            SinglyLinkedListNode node = new SinglyLinkedListNode(i);
            nodeList.add(node);
        }

        for (int i = 0; i < length - 1; i++) {
            nodeList.get(i).next = nodeList.get(i + 1);
        }

        return new SinglyLinkedList(nodeList.get(0), length);
    }

    @Test
    void detectLoop() {
        // List has cycle
        SinglyLinkedListNode firstNode = new SinglyLinkedListNode(1);
        SinglyLinkedListNode secondNode = new SinglyLinkedListNode(2);
        SinglyLinkedListNode thirdNode = new SinglyLinkedListNode(3);
        SinglyLinkedListNode fourthNode = new SinglyLinkedListNode(4);

        firstNode.next = secondNode;
        secondNode.next = thirdNode;
        thirdNode.next = fourthNode;
        fourthNode.next = firstNode;

        SinglyLinkedList listHasLoop = new SinglyLinkedList(firstNode, 4);
        assertTrue(listHasLoop.detectLoop());

        SinglyLinkedList listHasNoLoop = createSampleList(5);
        assertFalse(listHasNoLoop.detectLoop());
    }

    @Test
    void middle() {
        int oddNumberOfNode = 7;
        SinglyLinkedList list = createSampleList(oddNumberOfNode);
        assertEquals(oddNumberOfNode / 2 + 1, list.middle().value);
        int evenNumberOfNode = 8;
        list = createSampleList(evenNumberOfNode);
        assertEquals(evenNumberOfNode / 2, list.middle().value);

        // return null if empty
        list = new SinglyLinkedList();
        assertNull(list.middle());

        // return head if there is only one node
        list = createSampleList(1);
        assertEquals(list.getHead(), list.middle());
    }

    @Test
    void swap() {
        SinglyLinkedList list = createSampleList(5);
        assertEquals(1, list.getHead().value);
        assertEquals(5, list.getNth(4));
        list.swapNodes(1, 5);
        assertEquals(5, list.getHead().value);
        assertEquals(1, list.getNth(4));
    }

    @Test
    void clear() {
        SinglyLinkedList list = createSampleList(5);
        assertEquals(5, list.size());
        list.clear();
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void search() {
        SinglyLinkedList list = createSampleList(10);
        assertTrue(list.search(5));
        assertFalse(list.search(20));
    }

    @Test
    void deleteNth() {
        SinglyLinkedList list = createSampleList(10);
        assertTrue(list.search(7));
        list.deleteNth(6); // Index 6 has value 7
        assertFalse(list.search(7));
    }
    // Test to check whether the method reverseList() works fine
    @Test
    void reverseList() {

        // Creating a new LinkedList of size:4
        // The linkedlist will be 1->2->3->4->null
        SinglyLinkedList list = createSampleList(4);

        // Reversing the LinkedList using reverseList() method and storing the head of the reversed
        // linkedlist in a head node The reversed linkedlist will be 4->3->2->1->null
        SinglyLinkedListNode head = list.reverseListIter(list.getHead());

        // Recording the Nodes after reversing the LinkedList
        SinglyLinkedListNode firstNode = head; // 4
        SinglyLinkedListNode secondNode = firstNode.next; // 3
        SinglyLinkedListNode thirdNode = secondNode.next; // 2
        SinglyLinkedListNode fourthNode = thirdNode.next; // 1

        // Checking whether the LinkedList is reversed or not by comparing the original list and
        // reversed list nodes
        assertEquals(1, fourthNode.value);
        assertEquals(2, thirdNode.value);
        assertEquals(3, secondNode.value);
        assertEquals(4, firstNode.value);
    }

    // Test to check whether implemented reverseList() method handles NullPointer Exception for
    // TestCase where head==null
    @Test
    void reverseListNullPointer() {
        // Creating a linkedlist with first node assigned to null
        SinglyLinkedList list = new SinglyLinkedList();
        SinglyLinkedListNode first = list.getHead();

        // Reversing the linkedlist
        SinglyLinkedListNode head = list.reverseListIter(first);

        // checking whether the method works fine if the input is null
        assertEquals(head, first);
    }

    // Testing reverseList() method for a linkedlist of size: 20
    @Test
    void reverseListTest() {
        // Creating a new linkedlist
        SinglyLinkedList list = createSampleList(20);

        // Reversing the LinkedList using reverseList() method and storing the head of the reversed
        // linkedlist in a head node
        SinglyLinkedListNode head = list.reverseListIter(list.getHead());

        // Storing the head in a temp variable, so that we cannot loose the track of head
        SinglyLinkedListNode temp = head;

        int i = 20; // This is for the comparison of values of nodes of the reversed linkedlist
        // Checking whether the reverseList() method performed its task
        while (temp != null && i > 0) {
            assertEquals(i, temp.value);
            temp = temp.next;
            i--;
        }
    }
    // This is Recursive Reverse List Test
    // Test to check whether the method reverseListRec() works fine
    @Test
    void recursiveReverseList() {
        // Create a linked list: 1 -> 2 -> 3 -> 4 -> 5
        SinglyLinkedList list = createSampleList(5);

        // Reversing the linked list using reverseList() method
        SinglyLinkedListNode head = list.reverseListRec(list.getHead());

        // Check if the reversed list is: 5 -> 4 -> 3 -> 2 -> 1
        assertEquals(5, head.value);
        assertEquals(4, head.next.value);
        assertEquals(3, head.next.next.value);
        assertEquals(2, head.next.next.next.value);
        assertEquals(1, head.next.next.next.next.value);
    }

    @Test
    void recursiveReverseListNullPointer() {
        // Create an empty linked list
        SinglyLinkedList list = new SinglyLinkedList();
        SinglyLinkedListNode first = list.getHead();

        // Reversing the empty linked list
        SinglyLinkedListNode head = list.reverseListRec(first);

        // Check if the head remains the same (null)
        assertNull(head);
    }

    @Test
    void recursiveReverseListTest() {
        // Create a linked list with values from 1 to 20
        SinglyLinkedList list = createSampleList(20);

        // Reversing the linked list using reverseList() method
        SinglyLinkedListNode head = list.reverseListRec(list.getHead());

        // Check if the reversed list has the correct values
        int i = 20;
        SinglyLinkedListNode temp = head;
        while (temp != null && i > 0) {
            assertEquals(i, temp.value);
            temp = temp.next;
            i--;
        }
    }

    @Test
    void readWithEnhancedForLoopTest() {
        final var expected = new ArrayList<Integer>(Arrays.asList(10, 20, 30));

        SinglyLinkedList list = new SinglyLinkedList();
        for (final var x : expected) {
            list.insert(x);
        }

        var readElements = new ArrayList<Integer>();
        for (final var x : list) {
            readElements.add(x);
        }

        assertEquals(readElements, expected);
    }

    @Test
    void toStringTest() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        assertEquals("1->2->3", list.toString());
    }

    @Test
    void toStringForEmptyListTest() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertEquals("", list.toString());
    }

    @Test
    void countTest() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(10);
        list.insert(20);
        assertEquals(2, list.count());
    }

    @Test
    void countForEmptyListTest() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertEquals(0, list.count());
    }

    @Test
    void insertAndDeleteOperationsTest() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertHead(5);
        list.insertHead(7);
        list.insertHead(10);
        list.insert(3);
        list.insertNth(1, 4);
        assertEquals("10->7->5->3->1", list.toString());
        assertEquals(5, list.size());
        assertEquals(10, list.getNth(0));
        assertEquals(5, list.getNth(2));
        assertEquals(1, list.getNth(4));

        list.deleteHead();
        list.deleteNth(1);
        list.delete();
        assertEquals("7->3", list.toString());
        assertEquals(2, list.size());
        assertEquals(list.size(), list.count());

        list.clear();
        assertTrue(list.isEmpty());
        assertNull(list.getHead());
        Assertions.assertThrows(IndexOutOfBoundsException.class, list::delete);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> list.getNth(0));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> list.insertNth(10, -1));
    }

    @Test
    void deleteDuplicatesUpdatesSize() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(1);
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(3);
        list.insert(3);

        list.deleteDuplicates();

        assertEquals("1->2->3", list.toString());
        assertEquals(3, list.size());
        assertEquals(3, list.getNth(2));
    }

    @Test
    void setHeadUpdatesSize() {
        SinglyLinkedList list = new SinglyLinkedList();
        SinglyLinkedListNode head = new SinglyLinkedListNode(10, new SinglyLinkedListNode(20, new SinglyLinkedListNode(30)));

        list.setHead(head);

        assertFalse(list.isEmpty());
        assertEquals(3, list.size());
        assertEquals(20, list.getNth(1));
    }

    @Test
    void setHeadWithLoopSetsSizeToZero() {
        SinglyLinkedListNode first = new SinglyLinkedListNode(1);
        SinglyLinkedListNode second = new SinglyLinkedListNode(2);
        first.next = second;
        second.next = first;

        SinglyLinkedList list = new SinglyLinkedList();
        list.setHead(first);

        assertTrue(list.detectLoop());
        assertEquals(0, list.size());
    }
}
