package com.hft.observer;

import com.hft.model.Order;

public interface TradeObserver {
  void onTradeExecuted(Order buyOrder, Order sellOrder, double price);
}
