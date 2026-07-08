package com.harshitha.lob.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import com.harshitha.lob.model.Order;
import com.harshitha.lob.model.OrderSide;

public class CSVOrderReader {

    public List<Order> readOrders(String filePath) {

        List<Order> orders = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            reader.readLine(); // Skip header

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                long orderId = Long.parseLong(parts[0]);
                String symbol = parts[1];
                OrderSide side = OrderSide.valueOf(parts[2]);
                double price = Double.parseDouble(parts[3]);
                int quantity = Integer.parseInt(parts[4]);

                orders.add(
                        new Order(
                                orderId,
                                symbol,
                                side,
                                price,
                                quantity,
                                System.nanoTime()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }
}