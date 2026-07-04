package com.harshitha.lob;

import com.harshitha.lob.engine.MatchingEngine;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class Main {

    public static void main(String[] args) {

        MatchingEngine engine = new MatchingEngine();

        // Existing SELL order in the market
        engine.getOrderBook().addOrder(
                new Order(
                        1,
                        "AAPL",
                        OrderSide.SELL,
                        502,
                        80,
                        System.nanoTime()));

        // Incoming BUY order
        engine.processOrder(
                new Order(
                        2,
                        "AAPL",
                        OrderSide.BUY,
                        502,
                        50,
                        System.nanoTime()));

    }
}