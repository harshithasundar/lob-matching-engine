package com.harshitha.lob;

import java.util.List;

import com.harshitha.lob.engine.MatchingEngine;
import com.harshitha.lob.io.CSVOrderReader;
import com.harshitha.lob.model.Order;

public class Main {

    public static void main(String[] args) {

        MatchingEngine engine = new MatchingEngine();

        CSVOrderReader reader = new CSVOrderReader();

        List<Order> orders = reader.readOrders("data/sample_orders.csv");

        for (Order order : orders) {

            // System.out.println("\n================================");
            // System.out.println("Processing Order: " + order);
            // System.out.println("================================");

            engine.processOrder(order);

            // engine.getOrderBook().printOrderBook();
        }

        engine.getTradeHistory().printTrades();
        engine.getMetrics().printSummary();
        engine.getOrderBook().printOrderBook();

    }

}