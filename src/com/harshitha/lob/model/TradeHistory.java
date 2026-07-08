package com.harshitha.lob.model;

import java.util.ArrayList;
import java.util.List;

import com.harshitha.lob.model.Trade;

public class TradeHistory {

    private final List<Trade> trades;

    public TradeHistory() {
        trades = new ArrayList<>();
    }

    public void recordTrade(Trade trade) {
        trades.add(trade);
    }

    public List<Trade> getTrades() {
        return trades;
    }

    public void printTrades() {

        System.out.println("\n========== TRADE HISTORY ==========");

        if (trades.isEmpty()) {
            System.out.println("No trades executed.");
        } else {
            for (Trade trade : trades) {
                System.out.println(trade);
            }
        }

        System.out.println("===================================\n");
    }
}