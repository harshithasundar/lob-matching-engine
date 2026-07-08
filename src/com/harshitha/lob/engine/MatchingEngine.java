package com.harshitha.lob.engine;

import com.harshitha.lob.book.OrderBook;
import com.harshitha.lob.book.PriceLevel;
import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;
import com.harshitha.lob.model.Trade;
import com.harshitha.lob.model.TradeHistory;
import com.harshitha.lob.metrics.MarketMetrics;

public class MatchingEngine {

    private final OrderBook orderBook;
    private final TradeHistory tradeHistory;
    private final MarketMetrics metrics;

    public MatchingEngine() {
        orderBook = new OrderBook();
        tradeHistory = new TradeHistory();
        metrics = new MarketMetrics();
    }

    public OrderBook getOrderBook() {
        return orderBook;
    }

    public void processOrder(Order order) {
        metrics.recordOrder();

        if (order.getSide() == OrderSide.BUY) {
            processBuyOrder(order);
        } else {
            processSellOrder(order);
        }

    }

    private void processBuyOrder(Order buyOrder) {

        while (buyOrder.getQuantity() > 0) {

            PriceLevel bestAsk = orderBook.getBestAskLevel();

            // No sellers
            if (bestAsk == null) {
                break;
            }

            // Buy price too low
            if (buyOrder.getPrice() < bestAsk.getPrice()) {
                break;
            }

            Order sellOrder = bestAsk.peekFirstOrder();

            int tradedQty = Math.min(
                    buyOrder.getQuantity(),
                    sellOrder.getQuantity());

            sellOrder.setQuantity(
                    sellOrder.getQuantity() - tradedQty);

            buyOrder.setQuantity(
                    buyOrder.getQuantity() - tradedQty);
            bestAsk.reduceVolume(tradedQty);

            recordTrade(
                    buyOrder,
                    sellOrder,
                    tradedQty,
                    sellOrder.getPrice());

            // Remove seller if completely filled
            if (sellOrder.getQuantity() == 0) {

                bestAsk.removeFirstOrder();

                if (bestAsk.isEmpty()) {
                    orderBook.removeAskLevel(bestAsk.getPrice());
                }

            }

        }

        // Remaining BUY goes into book
        if (buyOrder.getQuantity() > 0) {
            orderBook.addOrder(buyOrder);
        }

    }

    private void processSellOrder(Order sellOrder) {

        while (sellOrder.getQuantity() > 0) {

            PriceLevel bestBid = orderBook.getBestBidLevel();

            // No buyers
            if (bestBid == null) {
                break;
            }

            // Best buyer won't pay enough
            if (sellOrder.getPrice() > bestBid.getPrice()) {
                break;
            }

            Order buyOrder = bestBid.peekFirstOrder();

            int tradedQty = Math.min(
                    sellOrder.getQuantity(),
                    buyOrder.getQuantity());

            buyOrder.setQuantity(
                    buyOrder.getQuantity() - tradedQty);

            sellOrder.setQuantity(
                    sellOrder.getQuantity() - tradedQty);
            bestBid.reduceVolume(tradedQty);

            recordTrade(
                    buyOrder,
                    sellOrder,
                    tradedQty,
                    sellOrder.getPrice());

            if (buyOrder.getQuantity() == 0) {

                bestBid.removeFirstOrder();

                if (bestBid.isEmpty()) {
                    orderBook.removeBidLevel(bestBid.getPrice());
                }

            }

        }

        if (sellOrder.getQuantity() > 0) {
            orderBook.addOrder(sellOrder);
        }

    }

    public TradeHistory getTradeHistory() {
        return tradeHistory;
    }

    private void recordTrade(
            Order buyOrder,
            Order sellOrder,
            int quantity,
            double price) {

        Trade trade = new Trade(
                buyOrder.getOrderId(),
                sellOrder.getOrderId(),
                price,
                quantity,
                System.nanoTime());

        tradeHistory.recordTrade(trade);
        metrics.recordTrade(quantity);
    }

    public MarketMetrics getMetrics() {
        return metrics;
    }

}