package com.hft.main;

import com.hft.model.Order;
import com.hft.model.OrderSide;
import com.hft.model.OrderBook;

public class MatchingEngine {
  public synchronized static void match(OrderBook orderBook) {
    while (!orderBook.getBuyOrders().isEmpty() && !orderBook.getSellOrders().isEmpty()) {
      Order bestBuy = orderBook.getBuyOrders().getFirst();
      Order bestSell = orderBook.getSellOrders().getFirst();

      if (bestBuy.getPrice() >= bestSell.getPrice()) {
        System.out.println("Match Found :) " + bestBuy.getSymbol() + " | Buy @" + bestBuy.getPrice() + " v/s Sell @" + bestSell.getPrice());

        orderBook.getBuyOrders().removeFirst();
        orderBook.getSellOrders().removeFirst();
      } else {
        break;
      }
    }
  } 
}
