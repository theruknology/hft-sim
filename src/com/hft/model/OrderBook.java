package com.hft.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class OrderBook {
  private String symbol;
  
  private List<Order> buyOrders;
  private List<Order> sellOrders;

  public OrderBook(String symbol) {
    this.symbol = symbol;
    this.buyOrders = new ArrayList<>();
    this.sellOrders = new ArrayList<>();
  }

  public void addOrder(Order order) {
    if (order.getSide() == OrderSide.BUY) {
      buyOrders.add(order);
      sortBuyOrders();
    } else {
      sellOrders.add(order);
      sortSellOrders();
    }
  }

  // Descending, Highest First
  public void sortBuyOrders() {
    Collections.sort(buyOrders, new Comparator<Order>() {
      @Override
      public int compare(Order o1, Order o2) {
        // return positive if o2 > o1 so swapt them, hence descending
        return Double.compare(o2.getPrice(), o1.getPrice());
      } 
    });
  }

  // Ascending Lowest First
  public void sortSellOrders() {
    // positive if o1 > o2, swaps them, therefore ascending.
    Collections.sort(sellOrders, (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice()));
  }

  public Order getBestBid() {
    if (buyOrders.size() == 0) {
      System.err.println("No buy orders yet!");
      return null;
    }
    return buyOrders.getFirst();
  }

  public List<Order> getBuyOrders() {
    return this.buyOrders;
  }

  public List<Order> getSellOrders() {
    return this.sellOrders;
  }

  public void display() {
    System.out.println("==================================");
    System.out.println("--- ORDER BOOK " + symbol + " ---");
    System.out.println("Buying: ");
    for (Order o: buyOrders) System.out.println("\t" + o);
    System.out.println("Selling: ");
    for (Order o: sellOrders) System.out.println("\t" + o);
    System.out.println("==================================");
  }
}