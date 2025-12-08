package com.hft.main;

import com.hft.model.Order;
import com.hft.model.OrderSide;

public class TradingEngine {
  public static void main(String[] args) {
    System.out.println("--- Im startin ts bro ---");

    // instantiating the objects
    Order order1 = new Order("AAPL", 100, 15050, OrderSide.BUY);
    Order order2 = new Order("TSLA", 50, 20050, OrderSide.SELL);
    Order order3 = new Order("ALPHABET", 10, 200.50, OrderSide.BUY);

    Order[] register = {order1, order2, order3};

    System.out.println(register[2]);

    // order1.priceInCents = 0;

    System.out.println("Placed " + order1);
    System.out.println("Total Value: $" + order1.calculateTotalValue());

    System.out.println("Placed " + order2);
    System.out.println("Total Value: $" + order2.calculateTotalValue());

    order1.setQuantity(-50);
  }
}