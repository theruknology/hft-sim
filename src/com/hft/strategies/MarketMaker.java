package com.hft.strategies;

import com.hft.model.Order;
import com.hft.model.OrderBook;
import com.hft.model.OrderSide;

public class MarketMaker extends TradingStrategy{
  public MarketMaker(String name, OrderBook orderBook) {
    super(name, orderBook);
  } 

  @Override
  public Order createOrder(String symbol, double currentPrice) {
    // buying at 1% discount
    double buyPrice = currentPrice*0.99;

    log("Analyzing " + symbol + " at $" + currentPrice + ". Placing Order at $" + buyPrice);

    return new Order(symbol, 10, buyPrice, OrderSide.BUY);
  }
}
