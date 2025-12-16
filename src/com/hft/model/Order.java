package com.hft.model;

import java.time.LocalDateTime;

interface Validatable {
  boolean validate();
}

public class Order implements Validatable{
  // private fields, encapsulation basically
  private String symbol;
  private int quantity;
  private long priceInCents; // 10.00 dollars -> 1000
  private OrderSide side;
  private LocalDateTime timestamp;

  // static ounter for unique ID's
  private static int orderIdCounter = 0;
  private final int orderId; // -> this won't change after setting cuz it's final

  // Constructor
  public Order() {
    this.orderId = ++orderIdCounter;
    this.timestamp = LocalDateTime.now();
  }

  // parameterized constructor: 
  public Order(String symbol, int quantity, long priceInCents, OrderSide side) {
    this(); // calls the default constructor for now to setup the id -> hmmmm
    this.symbol = symbol;
    this.quantity = quantity;
    this.priceInCents = priceInCents;
    this.side = side;
  }

  // parameterized constructor with dollars input
  public Order(String symbol, int quantity, double priceInDollars, OrderSide side) {
    this(symbol, quantity, (long) (priceInDollars * 100), side);
  }

  public boolean validate() {
    return quantity >= 0;
  }

  // Methods
  //  Getters
  public int getOrderId() {return orderId;}
  public String getSymbol() {return symbol;}
  public double getPrice() {return priceInCents / 100.0;}
  public OrderSide getSide() {return side;}
  public int getQuantity() {return quantity;}

  //  Setters
  public void setQuantity (int quantity) {
    if (quantity <= 0) {
      System.err.println("Error: Quantity must be positive.");
      return;
    }
    this.quantity = quantity;
  }
  public void setPrice (long price) {
    if (price <= 0)  {
      System.err.println("Error: Price can't be negative");
      return;
    }
    this.priceInCents = price;
  }

  // Biz Logic
  public double calculateTotalValue() {
    return (priceInCents * quantity) / 100.0;
  }

  @Override
  public String toString() {
    return "Order[" + orderId + "] " + side + " " + quantity + " " + symbol + " @ $" + getPrice();
  }

  public Order copy() {
    return new Order(this.symbol, this.quantity, this.priceInCents, this.side);
  }

}
