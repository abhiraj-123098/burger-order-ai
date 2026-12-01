package com.hackerrank.burger.beans;

import org.hibernate.validator.constraints.Range;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class OrderBean {

  private Integer orderId;

  @NotEmpty(message = "Burger name is a required field")
  private String burgerName;

  @NotNull(message = "Quantity should not be null")
  @Range(min = 1, max = 10, message = "Quantity should be in between 1 and 10")
  private Integer quantity;

  private Double totalCost;

  @NotEmpty(message = "Delivery Address is a required field")
  private String deliveryAddress;

  public Integer getOrderId() {
    return orderId;
  }

  public void setOrderId(Integer orderId) {
    this.orderId = orderId;
  }

  public String getBurgerName() {
    return burgerName;
  }

  public void setBurgerName(String burgerName) {
    this.burgerName = burgerName;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }

  public Double getTotalCost() {
    return totalCost;
  }

  public void setTotalCost(Double totalCost) {
    this.totalCost = totalCost;
  }

  public String getDeliveryAddress() {
    return deliveryAddress;
  }

  public void setDeliveryAddress(String deliveryAddress) {
    this.deliveryAddress = deliveryAddress;
  }

  @Override
  public String toString() {
    return "OrderBean [orderId=" + orderId + ", burgerName=" + burgerName + ", quantity=" + quantity
        + ", totalCost=" + totalCost + ", deliveryAddress=" + deliveryAddress + "]";
  }

}
