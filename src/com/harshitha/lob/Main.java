package com.harshitha.lob;

import com.harshitha.lob.book.OrderBook;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class Main {

    public static void main(String[] args) {

        OrderBook book = new OrderBook();

        book.addOrder(new Order(1, "AAPL", OrderSide.BUY, 500, 100, System.nanoTime()));
        book.addOrder(new Order(2, "AAPL", OrderSide.BUY, 501, 40, System.nanoTime()));
        book.addOrder(new Order(3, "AAPL", OrderSide.BUY, 499, 60, System.nanoTime()));

        book.addOrder(new Order(4, "AAPL", OrderSide.SELL, 503, 80, System.nanoTime()));
        book.addOrder(new Order(5, "AAPL", OrderSide.SELL, 502, 25, System.nanoTime()));

        System.out.println("Best Bid : " + book.getBestBid());

        System.out.println("Best Ask : " + book.getBestAsk());

    }

}