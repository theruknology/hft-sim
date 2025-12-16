package com.hft.observer;

import com.hft.model.Order;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class TradeLogger implements TradeObserver {
  private String filename;

  public TradeLogger(String filename) {
    this.filename = filename;
  }

  @Override
  public void onTradeExecuted(Order buyOrder, Order sellOrder, double price) {
    String logEntry = String.format("%s | MATCH | %s | %d shares @ $%.2f\n",
        LocalDateTime.now(), buyOrder.getSymbol(), buyOrder.getQuantity(), price);

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
      writer.write(logEntry);
      System.out.println(">> [DISK] Trade logged to " + filename);
    } catch (IOException e){
      System.err.println("CRITICAL: Could not log trade!" + e.getMessage());
    }
  }
}
