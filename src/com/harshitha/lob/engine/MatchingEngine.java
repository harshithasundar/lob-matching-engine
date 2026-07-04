package com.harshitha.lob.engine;

import com.harshitha.lob.book.OrderBook;
import com.harshitha.lob.book.PriceLevel;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class MatchingEngine {

    private final OrderBook orderBook;

    public MatchingEngine() {
        this.orderBook = new OrderBook();
    }

    public OrderBook getOrderBook() {
        return orderBook;
    }

    public void processOrder(Order order) {

        if (order.getSide() == OrderSide.BUY) {
            processBuyOrder(order);
        } else {
            processSellOrder(order);
        }

    }

    private void processBuyOrder(Order buyOrder) {

        PriceLevel bestAsk = orderBook.getBestAskLevel();

        if (bestAsk == null) {
            orderBook.addOrder(buyOrder);
            System.out.println("No sellers available. BUY order added to book.");
            return;
        }

        if (buyOrder.getPrice() < bestAsk.getPrice()) {
            orderBook.addOrder(buyOrder);
            System.out.println("Price does not cross. BUY order added to book.");
            return;
        }

        Order sellOrder = bestAsk.peekFirstOrder();

        int tradedQuantity = Math.min(
                buyOrder.getQuantity(),
                sellOrder.getQuantity());

        buyOrder.setQuantity(
                buyOrder.getQuantity() - tradedQuantity);

        sellOrder.setQuantity(
                sellOrder.getQuantity() - tradedQuantity);

        System.out.println("\n========== TRADE EXECUTED ==========");
        System.out.println("Price    : " + sellOrder.getPrice());
        System.out.println("Quantity : " + tradedQuantity);
        System.out.println("====================================");

        if (sellOrder.getQuantity() == 0) {
            bestAsk.removeFirstOrder();

            if (bestAsk.isEmpty()) {
                orderBook.removeAskLevel(bestAsk.getPrice());
            }
        }

        if (buyOrder.getQuantity() > 0) {
            orderBook.addOrder(buyOrder);
        }

    }

    private void processSellOrder(Order sellOrder) {

        orderBook.addOrder(sellOrder);

    }

}