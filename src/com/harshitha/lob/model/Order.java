package com.harshitha.lob.model;

import com.harshitha.lob.datastructures.Node;

public class Order {

    private final long orderId;

    private final String symbol;

    private final OrderSide side;

    private final double price;

    private int quantity;

    private final long timestamp;

    private OrderStatus status;
    private Node node;

    public Order(long orderId,
            String symbol,
            OrderSide side,
            double price,
            int quantity,
            long timestamp) {

        this.orderId = orderId;
        this.symbol = symbol;
        this.side = side;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = timestamp;

        this.status = OrderStatus.NEW;
    }

    public long getOrderId() {
        return orderId;
    }

    public String getSymbol() {
        return symbol;
    }

    public OrderSide getSide() {
        return side;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", symbol='" + symbol + '\'' +
                ", side=" + side +
                ", price=" + price +
                ", quantity=" + quantity +
                ", timestamp=" + timestamp +
                ", status=" + status +
                '}';
    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }
}