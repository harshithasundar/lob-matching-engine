package com.harshitha.lob.book;

import java.util.Comparator;
import java.util.TreeMap;

import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class OrderBook {

    private final TreeMap<Double, PriceLevel> bids;
    private final TreeMap<Double, PriceLevel> asks;

    public OrderBook() {
        bids = new TreeMap<>(Comparator.reverseOrder());
        asks = new TreeMap<>();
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

}