package com.hft.strategies;

import com.hft.model.Order;
import com.hft.model.OrderBook;
import com.hft.model.OrderSide;

public class AggressiveBot extends TradingStrategy{
  public AggressiveBot(String name, OrderBook orderBook) {
    super(name, orderBook);
  } 

  @Override
  public Order createOrder(String symbol, double currentPrice) {
    double buyPrice = currentPrice*1.01;
    log("Analyzing " + symbol + " at $" + currentPrice + ". Placing Order at $" + buyPrice);

    return new Order(symbol, 10, buyPrice, OrderSide.BUY);
  }
}
