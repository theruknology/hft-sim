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

    if (Math.random() > 0.5) {
      double buyPrice = currentPrice*0.99;
      return new Order(symbol, 10, buyPrice, OrderSide.BUY);
    } else {
      double sellPrice = currentPrice*1.01;
      return new Order(symbol, 10, sellPrice, OrderSide.SELL);
    }
  }
}
