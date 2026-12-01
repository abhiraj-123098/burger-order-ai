package com.hackerrank.burger.exceptions;

public class OrderNotFoundException extends RuntimeException {

  public OrderNotFoundException(
      String message) {
    super(message);
  }
}
