package com.harshitha.lob.book;

import com.harshitha.lob.datastructures.DoublyLinkedList;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.datastructures.Node;

public class PriceLevel {

    private final double price;
    private final DoublyLinkedList orders;
    private int totalVolume;

    public PriceLevel(double price) {
        this.price = price;
        this.orders = new DoublyLinkedList();
        this.totalVolume = 0;
    }

    public void addOrder(Order order) {

        Node node = orders.addLast(order);
        order.setNode(node);

        totalVolume += order.getQuantity();

    }

    public Order peekFirstOrder() {
        return orders.peekFirst();
    }

    public Order removeFirstOrder() {

        Order order = orders.removeFirst();

        if (order != null) {
            totalVolume -= order.getQuantity();
        }

        return order;
    }

    public double getPrice() {
        return price;
    }

    public int getTotalVolume() {
        return totalVolume;
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }

    public int getOrderCount() {
        return orders.size();
    }

    public DoublyLinkedList getOrders() {
        return orders;
    }

    public void removeOrder(Order order) {

        orders.remove(order.getNode());

        totalVolume -= order.getQuantity();

    }

    public void reduceVolume(int quantity) {
        totalVolume -= quantity;
    }
}