package com.hft.strategies;
import com.hft.model.Order;
import com.hft.model.OrderBook;
import com.hft.main.MatchingEngine;

public abstract class TradingStrategy implements Runnable {
  private String strategyName;
  private OrderBook orderBook;
  
  public TradingStrategy(String name, OrderBook orderBook) {
    this.strategyName = name;
    this.orderBook = orderBook;
  }

  public void log(String message) {
    System.out.println("[" + strategyName + "] \t" + message);
  }

  public abstract Order createOrder(String symbol, double currentPrice);

  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      try {

        Thread.sleep(500);

        double currentMarketPrice = 150.0 + (Math.random() * 5); 
        Order newOrder = createOrder("AAPL", currentMarketPrice);

        synchronized(orderBook) {
          orderBook.addOrder(newOrder);          
          System.err.println(strategyName + " placed: " + newOrder);

          MatchingEngine.match(orderBook);
        }
      } catch (InterruptedException e) {

        System.out.println(strategyName + " was interrupted");

      } catch (Exception e) {

        System.out.println("Unexpected Error: " + e.getMessage());

      }
    }
  }
}
