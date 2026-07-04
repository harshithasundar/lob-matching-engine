package com.harshitha.lob.datastructures;

import com.harshitha.lob.model.Order;

public class DoublyLinkedList {

    private Node head;
    private Node tail;

    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void addLast(Order order) {

        Node newNode = new Node(order);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {

            tail.setNext(newNode);

            newNode.setPrevious(tail);

            tail = newNode;
        }

        size++;
    }

    public Order peekFirst() {

        if (isEmpty()) {
            return null;
        }

        return head.getOrder();
    }

    public Order removeFirst() {

        if (isEmpty()) {
            return null;
        }

        Order removedOrder = head.getOrder();

        if (head == tail) {

            head = null;
            tail = null;

        } else {

            head = head.getNext();

            head.setPrevious(null);

        }

        size--;

        return removedOrder;
    }

}