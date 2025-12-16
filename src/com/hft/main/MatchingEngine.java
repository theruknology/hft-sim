package com.hft.main;

import com.hft.model.Order;
import com.hft.observer.TradeObserver;
// import com.hft.model.OrderSide;
import com.hft.model.OrderBook;

import java.util.ArrayList;
import java.util.List;

public class MatchingEngine {

  private static List<TradeObserver> observers = new ArrayList<>();

  public static void addObserver(TradeObserver observer) {
    observers.add(observer);
  } 

  private static void notifyTrade(Order buy, Order sell, double price) {
    for (TradeObserver obs : observers) {
      obs.onTradeExecuted(buy, sell, price);
    }
  }

  public synchronized static void match(OrderBook orderBook) {
    while (!orderBook.getBuyOrders().isEmpty() && !orderBook.getSellOrders().isEmpty()) {
      Order bestBuy = orderBook.getBuyOrders().getFirst();
      Order bestSell = orderBook.getSellOrders().getFirst();

      if (bestBuy.getPrice() >= bestSell.getPrice()) {

        double matchPrice = bestBuy.getPrice();

        notifyTrade(bestBuy, bestSell, matchPrice);

        orderBook.getBuyOrders().removeFirst();
        orderBook.getSellOrders().removeFirst();
      } else {
        break;
      }
    }
  } 
}
