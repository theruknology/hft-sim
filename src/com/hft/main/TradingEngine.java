package com.hft.main;

// import com.hft.model.Order;
import com.hft.model.OrderBook;
// import com.hft.model.OrderSide;
import com.hft.strategies.TradingStrategy;
import com.hft.strategies.AggressiveBot;
import com.hft.strategies.MarketMaker;

import com.hft.observer.TradeLogger;

public class TradingEngine {
  public static void main(String[] args) {
    OrderBook appleBook = new OrderBook("AAPL");

    TradeLogger logger = new TradeLogger("trades.csv");
    MatchingEngine.addObserver(logger);

    TradingStrategy bot1 = new MarketMaker("MarketMakerBot", appleBook);
    TradingStrategy bot2 = new AggressiveBot("AggressiveBot", appleBook);

    Thread t1 = new Thread(bot1);
    Thread t2 = new Thread(bot2);

    System.out.println("--- Starting Sessions ---");

    t1.start();
    t2.start();

    try {
      t1.join();
      t2.join();
    } catch (Exception e) {
      e.printStackTrace();
    }

    System.out.println("--- Session Ended ---");
    appleBook.display();
  }
}
