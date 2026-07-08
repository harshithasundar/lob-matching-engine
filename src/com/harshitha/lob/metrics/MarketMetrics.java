package com.harshitha.lob.metrics;

public class MarketMetrics {

    private int totalOrders;
    private int totalTrades;
    private long totalVolume;

    public void recordOrder() {
        totalOrders++;
    }

    public void recordTrade(int quantity) {
        totalTrades++;
        totalVolume += quantity;
    }

    public void printSummary() {

        System.out.println("\n========== MARKET SUMMARY ==========");

        System.out.println("Orders Processed : " + totalOrders);
        System.out.println("Trades Executed  : " + totalTrades);
        System.out.println("Volume Traded    : " + totalVolume);

        System.out.println("====================================");
    }
}