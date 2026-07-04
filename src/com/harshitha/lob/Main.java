package com.harshitha.lob;

import com.harshitha.lob.datastructures.DoublyLinkedList;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class Main {

    public static void main(String[] args) {

        DoublyLinkedList queue = new DoublyLinkedList();

        queue.addLast(new Order(1, "AAPL", OrderSide.BUY, 500, 100, System.nanoTime()));
        queue.addLast(new Order(2, "AAPL", OrderSide.BUY, 500, 50, System.nanoTime()));
        queue.addLast(new Order(3, "AAPL", OrderSide.BUY, 500, 25, System.nanoTime()));

        System.out.println("Queue Size: " + queue.size());

        System.out.println("First Order:");
        System.out.println(queue.peekFirst());

        System.out.println();

        System.out.println("Removing...");
        System.out.println(queue.removeFirst());

        System.out.println();

        System.out.println("New First:");
        System.out.println(queue.peekFirst());

        System.out.println();

        System.out.println("Queue Size: " + queue.size());
    }
}