package com.harshitha.lob.book;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.Map;

import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class OrderBook {

    private final TreeMap<Double, PriceLevel> bids;
    private final TreeMap<Double, PriceLevel> asks;
    private final Map<Long, Order> activeOrders;

    public OrderBook() {

        bids = new TreeMap<>(Comparator.reverseOrder());
        asks = new TreeMap<>();

        activeOrders = new HashMap<>();

    }

    public void addOrder(Order order) {

        TreeMap<Double, PriceLevel> book;

        if (order.getSide() == OrderSide.BUY) {
            book = bids;
        } else {
            book = asks;
        }

        PriceLevel level = book.get(order.getPrice());

        if (level == null) {
            level = new PriceLevel(order.getPrice());
            book.put(order.getPrice(), level);
        }

        level.addOrder(order);
        activeOrders.put(order.getOrderId(), order);
    }

    public Double getBestBid() {
        if (bids.isEmpty()) {
            return null;
        }
        return bids.firstKey();
    }

    public Double getBestAsk() {
        if (asks.isEmpty()) {
            return null;
        }
        return asks.firstKey();
    }

    public PriceLevel getBestBidLevel() {
        if (bids.isEmpty()) {
            return null;
        }
        return bids.firstEntry().getValue();
    }

    public PriceLevel getBestAskLevel() {
        if (asks.isEmpty()) {
            return null;
        }
        return asks.firstEntry().getValue();
    }

    public PriceLevel getBidLevel(double price) {
        return bids.get(price);
    }

    public PriceLevel getAskLevel(double price) {
        return asks.get(price);
    }

    public void removeBidLevel(double price) {
        bids.remove(price);
    }

    public void removeAskLevel(double price) {
        asks.remove(price);
    }

    public Order getOrder(long orderId) {
        return activeOrders.get(orderId);
    }

    public void removeOrder(long orderId) {
        activeOrders.remove(orderId);
    }

    public boolean cancelOrder(long orderId) {

        Order order = activeOrders.get(orderId);

        if (order == null) {
            return false;
        }

        TreeMap<Double, PriceLevel> book = order.getSide() == OrderSide.BUY ? bids : asks;

        PriceLevel level = book.get(order.getPrice());

        if (level == null) {
            return false;
        }

        level.removeOrder(order);

        if (level.isEmpty()) {
            book.remove(order.getPrice());
        }

        activeOrders.remove(orderId);

        return true;
    }

    public void printOrderBook() {

        System.out.println("\n========== ORDER BOOK ==========");

        System.out.println("\nBUY:");

        bids.forEach((price, level) -> System.out.println(price + " -> " + level.getTotalVolume()));

        System.out.println("\nSELL:");

        asks.forEach((price, level) -> System.out.println(price + " -> " + level.getTotalVolume()));

        System.out.println("\n===============================");
    }

}